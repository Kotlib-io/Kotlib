
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)

    // Serialization
    alias(libs.plugins.kotlinSerialization)

    // Room & KSP
    alias(libs.plugins.ksp)
    alias(libs.plugins.room)
}

kotlin {

    // ==================== iOS ====================

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    // ==================== Desktop ====================

    jvm()

    // ==================== JavaScript ====================

    js {
        browser()
        binaries.executable()
    }

    // ==================== WebAssembly ====================

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    // ==================== Android ====================

    android {
        namespace = "com.mmdpuff.kotlib.shared"

        compileSdk {
            version = release(
                libs.versions.android.compileSdk.get().toInt()
            ) {
                minorApiLevel =
                    libs.versions.android.compileSdkMinor.get().toInt()
            }
        }

        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }

        androidResources {
            enable = true
        }

        withHostTest {
            isIncludeAndroidResources = true
        }

        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner =
                "androidx.test.runner.AndroidJUnitRunner"
        }
    }

    // ==================== Source Sets ====================

    sourceSets {

        commonMain.dependencies {

            // ---------- Compose ----------
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.uiToolingPreview)

            // ---------- Lifecycle ----------
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)

            // ---------- Ktor ----------
            implementation(libs.ktor.client.core)
            implementation(libs.ktor.client.engine.defaults)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.ktor.client.logging)
            implementation(libs.ktor.client.auth)

            // ---------- Kotlinx ----------
            implementation(libs.kotlinx.coroutines.core)
            implementation(libs.kotlinx.serialization.json)
            implementation(libs.kotlinx.datetime)

            // ---------- Room ----------
            implementation(libs.room.runtime)

            // ---------- Navigation ----------
            implementation(libs.navigation.compose)

            // ---------- Koin ----------
            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.koin.compose.viewmodel.navigation)
        }

        androidMain.dependencies {

            // ---------- Compose ----------
            implementation(libs.compose.uiToolingPreview)

            // ---------- Coroutines ----------
            implementation(libs.kotlinx.coroutines.android)

            // ---------- Koin ----------
            implementation(libs.koin.android)

            // ---------- SQLite ----------
            implementation(libs.sqlite.bundled)
        }

        iosMain.dependencies {

            // ---------- SQLite ----------
            implementation(libs.sqlite.bundled)
        }

        jvmMain.dependencies {

            // ---------- Coroutines ----------
            implementation(libs.kotlinx.coroutinesSwing)

            // ---------- SQLite ----------
            implementation(libs.sqlite.bundled)
        }

        jsMain.dependencies {

            // ---------- Browser ----------
            implementation(libs.wrappers.browser)

            // ---------- SQLite ----------
            implementation(libs.sqlite.web)
        }

        wasmJsMain.dependencies {

            // ---------- SQLite ----------
            implementation(libs.sqlite.web)
        }

        commonTest.dependencies {

            // ---------- Kotlin Test ----------
            implementation(libs.kotlin.test)

            // ---------- Coroutines Test ----------
            implementation(libs.kotlinx.coroutines.test)

            // ---------- Ktor Test ----------
            implementation(libs.ktor.client.mock)

            // ---------- Koin Test ----------
            implementation(libs.koin.test)
        }

        getByName("androidDeviceTest").dependencies {
            implementation(libs.androidx.testRunner)
        }
    }
}

// ==================== Dependencies ====================

dependencies {

    // Android Compose Tooling
    androidRuntimeClasspath(libs.compose.uiTooling)

    // Room Compiler - Android
    add("kspAndroid", libs.room.compiler)

    // Room Compiler - iOS
    add("kspIosArm64", libs.room.compiler)
    add("kspIosSimulatorArm64", libs.room.compiler)

    // Room Compiler - Desktop
    add("kspJvm", libs.room.compiler)

    // Room Compiler - JavaScript
    add("kspJs", libs.room.compiler)

    // Room Compiler - WebAssembly
    add("kspWasmJs", libs.room.compiler)
}

// ==================== Room Configuration ====================

room3 {
    schemaDirectory("$projectDir/schemas")
}
