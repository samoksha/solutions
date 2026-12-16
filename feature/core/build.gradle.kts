plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
}

kotlin {
    iosArm64()
    iosSimulatorArm64()

    android {
        namespace = "com.example.solutions.feature.home.presentation"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
    }

    sourceSets {
        commonMain.dependencies {
//            implementation(projects.feature.home.domain)

            // Compose Multiplatform
//            implementation(libs.compose.runtime)
//            implementation(libs.compose.foundation)
//            implementation(libs.compose.material3)
//            implementation(libs.compose.components.resources)
//            implementation(libs.compose.ui)
//            implementation(libs.compose.uiToolingPreview)

            // Lifecycle & ViewModel
//            implementation(libs.jetbrains.lifecycle.viewmodel.compose)
//            implementation(libs.jetbrains.lifecycle.runtime.compose)

            // Navigation 3 (якщо екрани/маршрути фічі описуються тут)
//            implementation(libs.jetbrains.navigation3.ui)

            // Koin
//            implementation(libs.koin.compose.viewmodel)
        }
    }
}
