plugins {
    id("com.android.application")
}

android {
    namespace = "com.heronikostudios.teams"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2
        }
    }

    defaultConfig {
        applicationId = "com.heronikostudios.teams"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }

    // Use a committed-free local keystore when present (keeps installs
    // upgradeable without wiping data). When absent (e.g. CI), builds fall back
    // to the default debug signing so artifacts are still installable.
    val releaseKeystore = file("release.keystore")
    val hasKeystore = releaseKeystore.exists()
    signingConfigs {
        if (hasKeystore) {
            create("release") {
                storeFile = releaseKeystore
                storePassword = System.getenv("KEYSTORE_PASSWORD") ?: "teams123"
                keyAlias = System.getenv("KEY_ALIAS") ?: "teamswrapper"
                keyPassword = System.getenv("KEY_PASSWORD") ?: "teams123"
            }
        }
    }
    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
            // Same signature as release so switching between debug/release does
            // NOT wipe app data (keeps you logged in).
            if (hasKeystore) signingConfig = signingConfigs.getByName("release")
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            vcsInfo.include = false
            signingConfig = if (hasKeystore)
                signingConfigs.getByName("release")
            else
                signingConfigs.getByName("debug")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    lint {
        checkDependencies = true
        abortOnError = false
        ignoreWarnings = false
        showAll = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}

androidComponents {
    onVariants { variant ->
        variant.outputs.forEach { output ->
            @Suppress("UnstableApiUsage")
            output.outputFileName.set("TeamsLite-v${output.versionName.get()}.apk")
        }
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.20.0")
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.webkit:webkit:1.18.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.11.1")
    implementation("com.google.android.material:material:1.14.0")
}
