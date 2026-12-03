plugins { id("com.android.application") }

android {
    namespace = "com.maira.assistant"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.maira.assistant"
        minSdk = 24
        targetSdk = 34
        versionCode = 2
        versionName = "1.0.1"
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}
