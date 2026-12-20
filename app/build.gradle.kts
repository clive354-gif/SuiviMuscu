plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "fr.francois.suivimuscu"
    compileSdk = 34
    defaultConfig {
        applicationId = "fr.francois.suivimuscu"
        minSdk = 26
        targetSdk = 34
        versionCode = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
        versionName = "1." + (System.getenv("GITHUB_RUN_NUMBER") ?: "0")
    }
    signingConfigs {
        create("perso") {
            storeFile = file("clive354.keystore")
            storePassword = "clive354pass"
            keyAlias = "clive354"
            keyPassword = "clive354pass"
        }
    }
    buildTypes {
        getByName("debug") { signingConfig = signingConfigs.getByName("perso") }
        getByName("release") { isMinifyEnabled = false; signingConfig = signingConfigs.getByName("perso") }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
