plugins {
    id("com.android.application")
}

android {
    namespace = "net.cromo.cards.android"
    compileSdk = 35

    defaultConfig {
        applicationId = "net.cromo.cards.android"
        minSdk = 23
        targetSdk = 35
        versionCode = 3
        versionName = "0.1.2"
    }
}
