plugins {
    id("com.android.application")
}

android {
    namespace = "es.tartamoto.estacion"
    compileSdk = 35

    defaultConfig {
        applicationId = "es.tartamoto.estacion"
        minSdk = 23
        targetSdk = 35
        versionCode = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
        versionName = "1." + (System.getenv("GITHUB_RUN_NUMBER") ?: "0")
    }

    signingConfigs {
        create("propia") {
            storeFile = file("estacion.jks")
            storePassword = "estacion"
            keyAlias = "estacion"
            keyPassword = "estacion"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("propia")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    lint {
        abortOnError = false
        checkReleaseBuilds = false
    }
}
