plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.android.fooddeliveryapp"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.android.fooddeliveryapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    val googleAccompanistService_version = "0.34.0"
    val navigation_version = "2.7.7"
    val googleplayserviceslocation_version = "21.3.0"
    val kotlinCoroutines_version = "1.7.3"
    val kotlinCoroutines_android_version = "1.7.3"

// Accompanist Permissions: Memudahkan manajemen izin (Camera/Lokasi) pada Jetpack Compose
    implementation("com.google.accompanist:accompanist-permissions:$googleAccompanistService_version")

// Navigation Compose: Library untuk mengatur perpindahan halaman (Screen Navigation)
    implementation("androidx.navigation:navigation-compose:$navigation_version")

// Google Play Services Location: Digunakan untuk mendapatkan koordinat GPS pengguna
    implementation("com.google.android.gms:play-services-location:$googleplayserviceslocation_version")

// Coroutines: Digunakan untuk menjalankan tugas berat di background agar UI tidak lag
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:$kotlinCoroutines_android_version")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:$kotlinCoroutines_version")
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}