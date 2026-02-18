import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinxSerialization)
    id("org.jetbrains.kotlin.native.cocoapods")
}

val appVersion = "1.0.0" // cambia aquí solo una vez
val buildNumber = 1       // para tu control interno

kotlin {
    androidTarget {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }
    
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }
    
    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtime.compose)
            implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.10.0")
            implementation(libs.kotlinx.datetime)
            api(libs.datastore)
            api(libs.datastore.preferences)
            api(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.lifecycle.viewmodel)
            implementation(libs.navigation.compose)
            implementation("com.russhwolf:multiplatform-settings-no-arg:1.2.0")
            implementation(libs.kotlinx.coroutines.core)
            val ktorVersion = "3.3.2" // Usa una variable o la versión que quieras
            implementation("io.ktor:ktor-client-core:$ktorVersion")
            implementation("io.ktor:ktor-client-content-negotiation:$ktorVersion")
            implementation("io.ktor:ktor-serialization-kotlinx-json:$ktorVersion")

            val coilVersion = "3.3.0"
            implementation("io.coil-kt.coil3:coil-core:${coilVersion}")
            implementation("io.coil-kt.coil3:coil-compose:${coilVersion}")

            implementation("io.coil-kt.coil3:coil-network-ktor3:${coilVersion}")

        }
        androidMain.dependencies {
            implementation(compose.preview)
            implementation(libs.androidx.activity.compose)
            implementation(libs.koin.android)
            implementation(libs.koin.androidx.compose)
            implementation(libs.core.splashscreen)
            implementation(libs.accompanist.systemuicontroller) // O la versión más reciente
            implementation("org.jetbrains.kotlinx:kotlinx-coroutines-play-services:1.10.2")
            implementation("io.ktor:ktor-client-okhttp:3.3.2")
        }
        cocoapods {
            version = appVersion
            summary = "Supersoldier Project App"
            homepage = "https://supersoldierproject.com"
            ios.deploymentTarget = "15.0"
            podfile = project.file("../iosApp/Podfile")

//        pod("Google-Mobile-Ads-SDK")
            pod("GoogleSignIn")
            pod("FirebaseCore")
            pod("FirebaseAuth")
            pod("FirebaseStorage")
            pod("FirebaseFirestore")

            framework {
                baseName = "composeApp"
                isStatic = true
                binaryOption("bundleId", "com.supersoldierproject")
                linkerOpts.add("-framework")
                linkerOpts.add("Network")
            }
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

android {
    namespace = "com.erick.dragonz"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "com.erick.dragonz"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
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

dependencies {
    debugImplementation(compose.uiTooling)
}

