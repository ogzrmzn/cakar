package com.cakarsiren.simulator;

import android.app.Activity;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.UserMessagingPlatform;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Reklamlar (Google AdMob) ve izin formu (Google UMP).
 *
 * Kurallar:
 *  - Banner yalnızca ana ekranda (tema seçimi) görünür; ışıklar yanarken reklam yoktur.
 *  - Geçiş reklamı yalnızca bir temadan ana ekrana dönerken gösterilir: uygulama açıldıktan sonra ilk 3 dakika hiç,
 *    sonra en az 4 dönüşte bir ve en az 4 dakika arayla (doğal bir ara; kullanıcıyı yarıda kesmez).
 *  - Avrupa Ekonomik Alanı / Birleşik Krallık / İsviçre'de önce Google'ın izin formu gösterilir;
 *    reklam ancak izin bilgisi reklam istemeye uygun olduğunda yüklenir.
 * Kimlikler android/admob.properties dosyasındadır (BuildConfig'e derlenir).
 */
final class Ads {
    private static final long FIRST_DELAY_MS = 3 * 60 * 1000;        // açılıştan sonra ilk 3 dk geçiş reklamı yok
    private static final long INTERSTITIAL_GAP_MS = 4 * 60 * 1000;   // iki geçiş reklamı arası en az 4 dk
    private static final int INTERSTITIAL_EVERY = 4;                 // en az 4 ana ekrana dönüşte bir

    private final Activity act;
    private final FrameLayout bannerBox;
    private final ConsentInformation consent;
    private final AtomicBoolean started = new AtomicBoolean(false);

    private AdView banner;
    private boolean bannerLoaded = false, bannerWanted = false;
    private InterstitialAd interstitial;
    private boolean loadingInterstitial = false;
    private final long openedAt = SystemClock.elapsedRealtime();
    private long lastInterstitial = 0;
    private int returns = 0;
    private boolean showing = false;   // tam ekran reklam açık mı

    Ads(Activity act, FrameLayout bannerBox) {
        this.act = act;
        this.bannerBox = bannerBox;
        this.consent = UserMessagingPlatform.getConsentInformation(act);
    }

    /** İzin bilgisini güncelle, gerekirse formu göster, sonra reklamları başlat. */
    void start() {
        ConsentRequestParameters params = new ConsentRequestParameters.Builder().build();
        consent.requestConsentInfoUpdate(act, params,
                () -> UserMessagingPlatform.loadAndShowConsentFormIfRequired(act, formError -> init()),
                requestError -> init());
        // Önceki oturumdan izin varsa beklemeden başla
        if (consent.canRequestAds()) init();
    }

    private void init() {
        if (!consent.canRequestAds() || !started.compareAndSet(false, true)) return;
        new Thread(() -> {
            MobileAds.initialize(act, status -> { });
            act.runOnUiThread(() -> { loadBanner(); loadInterstitial(); });
        }).start();
    }

    // ---------------- Banner ----------------
    private void loadBanner() {
        if (act.isFinishing() || banner != null) return;
        banner = new AdView(act);
        banner.setAdUnitId(BuildConfig.ADMOB_BANNER_ID);
        banner.setAdSize(adaptiveSize());
        banner.setAdListener(new AdListener() {
            @Override public void onAdLoaded() { bannerLoaded = true; updateBanner(); }
            @Override public void onAdFailedToLoad(@NonNull LoadAdError e) { bannerLoaded = false; updateBanner(); }
        });
        bannerBox.addView(banner, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL));
        banner.loadAd(new AdRequest.Builder().build());
    }

    private AdSize adaptiveSize() {
        DisplayMetrics m = act.getResources().getDisplayMetrics();
        int widthDp = (int) (m.widthPixels / m.density);
        return AdSize.getLargeAnchoredAdaptiveBannerAdSize(act, widthDp);
    }

    /** Sayfa ana ekrandayken true, başka ekrandayken false gönderir. */
    void setBannerWanted(boolean wanted) {
        bannerWanted = wanted;
        updateBanner();
    }

    private void updateBanner() {
        bannerBox.setVisibility(bannerWanted && bannerLoaded ? View.VISIBLE : View.GONE);
    }

    // ---------------- Geçiş (tam ekran) reklamı ----------------
    private void loadInterstitial() {
        if (act.isFinishing() || interstitial != null || loadingInterstitial || !consent.canRequestAds()) return;
        loadingInterstitial = true;
        InterstitialAd.load(act, BuildConfig.ADMOB_INTERSTITIAL_ID, new AdRequest.Builder().build(),
                new InterstitialAdLoadCallback() {
                    @Override public void onAdLoaded(@NonNull InterstitialAd ad) { interstitial = ad; loadingInterstitial = false; }
                    @Override public void onAdFailedToLoad(@NonNull LoadAdError e) { interstitial = null; loadingInterstitial = false; }
                });
    }

    /** Bir temadan ana ekrana dönüldü: kurallara uyuyorsa geçiş reklamını göster. */
    void onReturnHome() {
        returns++;
        long now = SystemClock.elapsedRealtime();
        boolean due = returns >= INTERSTITIAL_EVERY && now - openedAt >= FIRST_DELAY_MS
                && (lastInterstitial == 0 || now - lastInterstitial >= INTERSTITIAL_GAP_MS);
        if (!due || interstitial == null) { loadInterstitial(); return; }
        InterstitialAd ad = interstitial;
        interstitial = null;
        ad.setFullScreenContentCallback(new FullScreenContentCallback() {
            @Override public void onAdDismissedFullScreenContent() { showing = false; loadInterstitial(); }
            @Override public void onAdFailedToShowFullScreenContent(@NonNull com.google.android.gms.ads.AdError e) { showing = false; loadInterstitial(); }
        });
        lastInterstitial = now;
        returns = 0;
        showing = true;
        ad.show(act);
    }

    // ---------------- Gizlilik seçenekleri ----------------
    boolean privacyOptionsRequired() {
        return consent.getPrivacyOptionsRequirementStatus() == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED;
    }

    void showPrivacyOptions() {
        UserMessagingPlatform.showPrivacyOptionsForm(act, formError -> {
            // İzin değişmiş olabilir: reklam istenebiliyorsa başlat
            init();
        });
    }

    /** Tam ekran reklam açıkken WebView sayaçları durdurulmamalı (reklam da WebView'dir; donarsa kapatılamaz). */
    boolean isShowingFullScreen() { return showing; }

    // ---------------- Yaşam döngüsü ----------------
    void pause()   { if (banner != null) banner.pause(); }
    void resume()  { if (banner != null) banner.resume(); }
    void destroy() { if (banner != null) { banner.destroy(); banner = null; } }
}
