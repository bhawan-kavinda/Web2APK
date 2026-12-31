plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.web2apk" // CHANGE: must match MainActivity package
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.web2apk" // CHANGE: package ID
        minSdk = 24
        targetSdk = 36
        versionCode = 1        // CHANGE
        versionName = "1.0"    // CHANGE
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // TODO: add signingConfigs here (read from environment secrets)
}
