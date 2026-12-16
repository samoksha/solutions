plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.kotlinSerialization)
}

kotlin {
    iosArm64()
    iosSimulatorArm64()

    android {
        namespace = "com.example.solutions.feature.home.data"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
    }

    sourceSets {
        commonMain.dependencies {
//            implementation(projects.feature.home.domain)

//            implementation(libs.koin.core)

            implementation(libs.kotlinx.serialization.json)
        }

        androidMain.dependencies {
            // Android-specific drivers (e.g., Ktor OkHttp or Android databases)
        }

        iosMain.dependencies {
            // iOS-specific drivers (e.g., Ktor Darwin or native databases)
        }
    }
}
