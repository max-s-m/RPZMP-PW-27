plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.pw27"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.pw27"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (file("substation-release.jks").exists()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
        debug {
            isMinifyEnabled = false
        }
    }

    flavorDimensions += "environment"
    productFlavors {
        create("training") {
            dimension = "environment"
            applicationIdSuffix = ".training"
            versionNameSuffix = "-training"
            buildConfigField("String", "SUBSTATION_MODE", "\"Навчальний стенд ПС-17\"")
            buildConfigField("int", "ALERT_LIMIT_MW", "25")
        }
        create("production") {
            dimension = "environment"
            buildConfigField("String", "SUBSTATION_MODE", "\"Промислова підстанція АУ-17\"")
            buildConfigField("int", "ALERT_LIMIT_MW", "35")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    signingConfigs {
        create("release") {
            val ksFile = file("substation-release.jks")
            if (ksFile.exists()) {
                storeFile = ksFile
                storePassword =
                    project.findProperty("RELEASE_STORE_PASSWORD") as String? ?: "substation17"
                keyAlias = project.findProperty("RELEASE_KEY_ALIAS") as String? ?: "substation_key"
                keyPassword =
                    project.findProperty("RELEASE_KEY_PASSWORD") as String? ?: "substation17"
            }
        }
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7")
}