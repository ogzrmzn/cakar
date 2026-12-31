# Çakar & Siren Simülatörü

Film, video ve eğlence için ışık ve siren efektleri. Tek bir HTML dosyası (PWA) ve aynı dosyayı
içinde taşıyan bir Android uygulaması.

> ⚠️ Yalnızca eğlence, oyun ve film çekimi içindir. Trafikte veya araç camında kullanmak yasa dışıdır.
> ⚡ Yanıp sönen ışıklar içerir; ışığa duyarlı epilepsisi olanlar kullanmamalıdır.

## Klasörler

| Yol | İçerik |
|---|---|
| `index.html`, `sw.js`, `manifest.webmanifest`, ikonlar | Web sürümü (tek dosya + çevrimdışı çalışma) |
| `tasarim/ikon-kaynak.png` | Uygulama ikonunun kaynak görseli (tüm ikon boyutları bundan üretildi) |
| `android/` | Android projesi (WebView kabuğu, `assets/www/index.html`) |
| `dist/cakar-siren-1.3.aab` | Play Console paketi, sürüm 1.3 (yeni yükleme anahtarıyla imzalı). **AdMob test kimlikleriyle** derlendi: gerçek kimlikler girilip yeniden derlenmeden üretime yüklenmemeli |
| `dist/cakar-siren-1.3-test.apk` | Sürüm 1.3 test paketi (aynı anahtarla imzalı) |
| `play-store/magaza-metinleri.md` | Mağaza adı, kısa ve tam açıklama (Türkçe + İngilizce) |
| `play-store/tr/`, `play-store/en/` | Ekran görüntüleri (1080×1920 / 1920×1080) ve tanıtım görseli 1024×500 |
| `play-store/icon-512.png` | Mağaza ikonu 512×512 |
| `privacy.html` | Gizlilik politikası (TR + EN): https://ogzrmzn.github.io/cakar/privacy.html |
| `android/admob.properties` | AdMob kimlikleri (şimdilik Google test kimlikleri) |

## Telefonda hızlı test

- **Android uygulaması:** `dist/cakar-siren-1.3-test.apk` dosyasını telefona indirip kurun
  ("bilinmeyen kaynaklara izin ver" gerekir). Yükleme anahtarı yenilendiği için telefonda 1.2 test sürümü
  kuruluysa önce onu kaldırın.
- **Tarayıcıda:** https://ogzrmzn.github.io/cakar/ (`gh-pages` dalından yayınlanır). Yardım ekranındaki
  **Ana ekrana ekle** ile uygulama gibi kurulabilir.

## Sürüm 1.3

- **Reklamlar (Google AdMob):** banner yalnızca ana ekranda (ışıklar yanarken reklam yok); tam ekran geçiş reklamı
  yalnızca temadan ana ekrana dönerken, açılıştan sonra ilk 3 dakika hiç, sonra en az 4 dönüşte bir ve en az 4 dakika arayla. Avrupa / Birleşik Krallık /
  İsviçre'de ilk açılışta Google'ın izin formu çıkar; Yardım ekranında **Reklam gizlilik ayarları** düğmesi görünür.
  Reklamlar yalnızca Android'de; web sürümünde reklam yok. Bu yüzden uygulama artık **INTERNET** izni kullanıyor.
- **Varsayılan hızlar:** *12 LED Çakar* gerçekçi hızda 5 flaş/sn · Orijinal · Yelp; *Beyaz Ortalı* gerçekçi hızda 7,2 flaş/sn · Dörtlü · Phaser açılır. *Gerçekçi hız* açık/kapalı da temaya göre kaydedilir.
- **Hız kaydı:** bir temada hızı değiştirirseniz o temaya kaydedilir; uygulamayı kapatıp telefonu yeniden başlatsanız
  da aynı hızla açılır. Hızına dokunulmamış temalar orta hızda açılır.
- **Ekran parlaklığı** (Android, Ayarlar → Görünüm → *Ekranı en parlak yap*, varsayılan açık): tema açıkken ekran
  en parlak olur; ana ekrana dönünce veya uygulamadan çıkınca telefonun kendi parlaklığına döner. Sistem ayarına
  dokunmaz, izin istemez.
- **Gizlilik politikası:** Yardım ekranının altında bağlantısı var.

- **İngilizce dil desteği:** telefon / tarayıcı dili Türkçe değilse uygulama İngilizce açılır (*Beacon & Siren*). Yardım ekranındaki **Language: English / Dil: Türkçe** düğmesiyle elle değiştirilebilir. Android'de uygulama adı da dile göre değişir.

- **Sadeleştirme:** *Akan*, *Strobe* ve *Dönüşüm* desenleri, *Turuncu* teması ve *Hi-Lo*, *Uyarı Bip*, *Parti* sesleri kaldırıldı. Kalan desenler: Orijinal (12 LED), Çift, Dörtlü, Döner · sesler: Wail, Yelp, Phaser.
- **Hız:** her tema orta hızda (1,5 flaş/sn; gerçekçi hızda 6) açılır.

- **Yeni uygulama ikonu:** parlak kırmızı çakar kubbesi, iki yanda mavi-kırmızı siren dalgaları (Android tüm boyutlar + uyarlanabilir ikon, web, Play Store).
- **LED'lerin içi artık kendi renginde:** yanan LED'ler kırmızı ve mavi dolu yanıyor, ortada yalnızca hafif bir beyaz parlama var (tüm temalar, özellikle *Çok güçlü* ışıkta).

`versionCode` 4, `versionName` "1.3". Play Console'a yüklenecek imzalı `.aab` yükleme anahtarıyla derlenmelidir (aşağıdaki derleme adımları).

- **Uyarı yalnızca ilk açılışta:** Sonraki açılışlarda doğrudan ana ekran açılır. Uyarılar ve kullanım ipuçları
  ana ekrandaki **(i) Yardım** ekranında: nasıl kullanılır, klavye kısayolları, **Ana ekrana ekle**, **Paylaş**,
  **Ayarları sıfırla**.
- **Canlı ekrandan çıkmadan tema değiştir:** başlıktaki ‹ › okları veya ışıklara sağa-sola kaydırma.
- **Işık gücü** (Ayarlar → Görünüm): her temada *Normal · Güçlü · Çok güçlü*. 12 LED Çakar varsayılan olarak *Çok güçlü*.
- **Ses kartına dokununca** o ses hemen çalar; siren çalarken butonda yumuşak bir halka döner.
- **Geri tuşu** önce ayarlar panelini / yardım ekranını kapatır, sonra ana ekrana döner.
- **Son kullanılan tema** ana ekranda rozetle işaretlenir.
- **Klavye kısayolları** (bilgisayarda): Boşluk siren · H korna · ← → tema · ↑ ↓ hız · 1–4 desen · S ayarlar · F tam ekran · Esc geri.
- İlk kullanımda bir kez ipucu; Android'de butonlarda hafif titreşim.
- Siren ve korna sesleri boş zamanda önceden hazırlanır (ilk basışta bekleme olmaz); ses desteklenmiyorsa uyarı verilir.
- **Daha akıcı çizim:** ekran boyu ışık efektleri renk başına tek seferde çizilir (çok bölmeli temalarda belirgin hız artışı).

## AdMob'u gerçek kimliklerle açma

`android/admob.properties` dosyasında şu an Google'ın **test kimlikleri** var: reklamlar "Test Ad" yazısıyla
görünür ve gelir getirmez. Yayından önce:

1. [AdMob](https://admob.google.com) → **Uygulamalar → Uygulama ekle** → Android, "Google Play'de listelendi mi?" → Hayır
   (henüz yayında değilse) → ad: *Çakar & Siren*.
2. Uygulamanın içinde iki reklam birimi oluşturun: **Banner** ve **Geçiş (Interstitial)**.
3. Üç kimliği `android/admob.properties` içine yazın (`appId` `~` içerir, birimler `/` içerir) ve paketi yeniden derleyin.
4. AdMob → **Gizlilik ve mesajlaşma → GDPR**: bir izin mesajı oluşturup yayınlayın (Avrupa'daki izin formu buradan gelir).
5. Play Console'da uygulama yayına girince AdMob'da uygulamayı mağaza girişine bağlayın ve
   `https://ogzrmzn.github.io/cakar/app-ads.txt` için AdMob'un verdiği satırla bir `app-ads.txt` ekleyin
   (geliştirici web sitesi alanına `https://ogzrmzn.github.io/cakar/` yazın).

Gerçek reklamlara kendiniz dokunmayın ve kendi telefonunuzda test ederken test kimliklerini kullanın; aksi halde
AdMob hesabı kapatılabilir.

## Play Console formları

- **Gizlilik politikası:** `https://ogzrmzn.github.io/cakar/privacy.html`
- **Reklam içeriyor:** Evet.
- **Reklam kimliği:** Evet, reklam için kullanılıyor (AdMob).
- **Veri güvenliği:** Veri toplanıyor / paylaşılıyor → *Cihaz veya diğer kimlikler* (reklam kimliği), *Uygulama
  etkinliği* (uygulama etkileşimleri), *Yaklaşık konum* (IP'den), *Uygulama bilgileri ve performansı* (çökme ve
  teşhis kayıtları) → amaç: Reklamcılık veya pazarlama, Analiz, Dolandırıcılığı önleme. Aktarım sırasında şifreli: Evet.
  Kullanıcı veri silme isteyebilir mi: Hayır (uygulamada hesap yok; veriler Google'da). Hesap oluşturma yok.
- **Hedef kitle:** 13 yaş ve üstü (çocuklara yönelik değil; yanıp sönen ışık uyarısı var).
- **İçerik derecelendirmesi anketi:** şiddet, cinsellik, kumar vb. yok → genelde *Herkes / PEGI 3*.
- **Uygulama kategorisi:** Eğlence.

## Önceki eklemeler

- **12 LED Çakar teması:** Tek sıra 12 LED (solda 6 kırmızı, sağda 6 mavi), diğer temalarla aynı görünüm.
  Kendi **Orijinal** deseni: kırmızı 1–3 + mavi 7–9 birlikte 3 kez çakar → kırmızı 4–6 + mavi 10–12 birlikte 3 kez çakar.
- Ayarlar paneli yarı saydam; tarayıcı tam ekrandan kendiliğinden çıkarsa bir sonraki dokunuşta geri gelir.

## Sürüm 1.2

- **Ayarlar paneli yeniden tasarlandı:** Işık deseni seçimi panelin içine, Siren sesi'nin üstüne taşındı
  (ikonlu kartlar). Hız büyük rakamla gösterilir; hızlı mod ayrı bir kartta; ses seviyesi siren sesinin altında.
  Seçili kartlar temanın renkleriyle vurgulanır. Canlı ekranın altında yalnızca 3 buton kalır.

## Sürüm 1.1 — neler değişti

- **Yeni tasarım:** Ana ekranda tema kartları; temaya dokununca doğrudan tam ekran ışık.
  Canlı ekranda yalnızca 3 buton (Siren, Korna, Ayarlar).
- **Yeni temalar:** *LED Tepe Lambası* (8 modüllü ışık çubuğu, sıralı çakma) ve
  *Beyaz Ortalı* (mavi-kırmızı, ortada çapraz çakan beyazlar). Toplam 7 tema.
- **Yeni desenler:** *Dörtlü* (4'lü hızlı flaş) ve *Akan* (soldan sağa sıralı).
- **Hız:** Normal modda 1–3 flaş/sn. **Hızlı mod** (onaylı) gerçek tepe lambaları gibi 12 flaş/sn'ye kadar çıkar;
  bu modda tüm ekranı aydınlatan efektler kapatılır.
- **Döndürme:** Uygulama telefonun döndürme kilidinden bağımsız döner; canlı ekrandaki
  döndürme butonu Otomatik → Yatay → Dikey arasında geçer. Yatay ekran için ayrı düzenler.
- **Sesler yeniden yazıldı:** Her ses önceden hesaplanmış, kesintisiz bir döngüdür
  (takılma / kayma olmaz). Wail, Yelp, Phaser, Hi-Lo, Uyarı Bip, Parti.
- **Polis kornası:** Elektronik siren "air horn" tonu: kare dalga, saniyede ~85 kez
  450→1350 Hz tarama → kalın, vızıltılı ses. Korna basılıyken siren kısılır.

## Android derleme

```bash
cd android
./gradlew bundleRelease
```

İmzalı paket için proje klasörüne `upload-keystore.jks` ve `keystore.properties` dosyalarını koyun
(bu dosyalar `.gitignore` ile depodan hariç tutulur, **asla yüklemeyin**).
Yeni sürümde `android/app/build.gradle.kts` içindeki `versionCode`'u artırın.
