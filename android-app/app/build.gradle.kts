plugins { id("com.android.application") }

android {
    namespace = "de.dggeissinger.tradingintelligenceai"
    compileSdk = 36

    defaultConfig {
        applicationId = "de.dggeissinger.tradingintelligenceai"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
        release { isMinifyEnabled = false }
    }
}
