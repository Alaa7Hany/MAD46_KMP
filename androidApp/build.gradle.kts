import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.androidApplication)
    kotlin("android") // Required for the Android App module to compile Kotlin
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_11
    }
}

dependencies {
    implementation(project(":shared")) // Ensures proper linking to the shared KMP module

    implementation(libs.androidx.activity.compose)
    implementation(libs.compose.uiToolingPreview)

    // Coil for Compose (image loading)
    implementation(libs.coil.compose)

    // Koin Android and Koin Compose
    implementation("io.insert-koin:koin-android:4.2.2")
    implementation("io.insert-koin:koin-androidx-compose:4.2.2")

    // AndroidX ViewModel KTX
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.11.0")
    debugImplementation(libs.compose.uiTooling)
}

android {
    namespace = "com.example.kmptest"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.kmptest"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}