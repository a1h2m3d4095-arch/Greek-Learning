plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "gr.greeklearning.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "gr.greeklearning.app"
        minSdk = 23
        targetSdk = 35
        versionCode = 2
        versionName = "1.1"
    }
}
