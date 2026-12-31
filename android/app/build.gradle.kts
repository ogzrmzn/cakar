import java.util.Properties

plugins {
    id("com.android.application")
}

// İmzalama bilgileri keystore.properties dosyasından okunur (bu dosyayı kimseyle paylaşmayın!)
val keystoreProps = Properties().apply {
    val f = rootProject.file("keystore.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}

// AdMob kimlikleri admob.properties dosyasından okunur (şimdilik Google'ın test kimlikleri)
val admob = Properties().apply {
    val f = rootProject.file("admob.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}
fun admobId(key: String, test: String) = admob.getProperty(key, test).trim()

android {
    namespace = "com.cakarsiren.simulator"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.cakarsiren.simulator"   // Play'e ilk yüklemeden sonra DEĞİŞTİRİLEMEZ
        minSdk = 24                                   // Android 7.0 ve üzeri
        targetSdk = 36                                // Play'in güncel hedef API şartı
        versionCode = 4                               // Her yeni yüklemede 1 artırın
        versionName = "1.3"

        manifestPlaceholders["admobAppId"] = admobId("appId", "ca-app-pub-3940256099942544~3347511713")
        buildConfigField("String", "ADMOB_BANNER_ID", "\"" + admobId("bannerId", "ca-app-pub-3940256099942544/9214589741") + "\"")
        buildConfigField("String", "ADMOB_INTERSTITIAL_ID", "\"" + admobId("interstitialId", "ca-app-pub-3940256099942544/1033173712") + "\"")
    }

    signingConfigs {
        create("upload") {
            if (keystoreProps.isNotEmpty()) {
                storeFile = rootProject.file(keystoreProps.getProperty("storeFile"))
                storePassword = keystoreProps.getProperty("storePassword")
                keyAlias = keystoreProps.getProperty("keyAlias")
                keyPassword = keystoreProps.getProperty("keyPassword")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            if (keystoreProps.isNotEmpty()) signingConfig = signingConfigs.getByName("upload")
        }
    }

    buildFeatures {
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    // Yerel dosyaları güvenli bir https adresinden sunmak için (WebViewAssetLoader)
    implementation("androidx.webkit:webkit:1.14.0")
    // Reklamlar (Google AdMob) ve Avrupa için izin formu (Google UMP)
    implementation("com.google.android.gms:play-services-ads:25.6.0")
    implementation("com.google.android.ump:user-messaging-platform:3.2.0")
}
