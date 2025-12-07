plugins {
    kotlin("multiplatform")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0"
    id("com.android.application")
}

kotlin {
    jvmToolchain(17)
}

group = "com.homefinancas"
version = "1.0-SNAPSHOT"

kotlin {
    androidTarget() // Android

    jvm("desktop") // Desktop

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material3)
                implementation(compose.components.resources)
            }
        }

        val androidMain by getting {
            dependencies {
                implementation("androidx.activity:activity-compose:1.9.0")
            }
        }

        val desktopMain by getting {
            dependencies {
                implementation(compose.desktop.currentOs)
            }
        }
    }
}

android {
    compileSdk = 34
    defaultConfig {
        applicationId = "com.homefinancas.app"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    namespace = "com.homefinancas.app"
}

compose.desktop {
    application {
        mainClass = "com.homefinancas.desktop.MainKt"
    }
}
