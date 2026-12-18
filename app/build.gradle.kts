plugins {
    id("com.android.application")
}

android {
    namespace = "com.ruinstudio.ruinlauncher"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ruinstudio.ruinlauncher"
        minSdk = 23
        targetSdk = 28
        versionCode = 1
        versionName = "1.0.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
