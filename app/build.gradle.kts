plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.perkasajaya.sales"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.perkasajaya.sales"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        // Alamat web yang dibuka aplikasi. Ganti di sini bila domain berubah.
        buildConfigField("String", "APP_URL", "\"https://salesperkasa.xo.je\"")
    }

    buildFeatures { buildConfig = true }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.6.1")
}
