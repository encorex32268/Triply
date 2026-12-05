package com.lihan.triply.convention

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryExtension
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile

internal fun Project.configureAndroidLibraryTarget() {
    extensions.configure<KotlinMultiplatformExtension> {
        extensions.configure<KotlinMultiplatformAndroidLibraryExtension> {
            namespace = pathToPackageName()
            compileSdk {
                version = release(libs.findVersion("projectCompileSdkVersion").get().toString().toInt()) {
                    minorApiLevel = libs.findVersion("projectCompileSdkMinorVersion").get().toString().toInt()
                }
            }
            minSdk = libs.findVersion("projectMinSdkVersion").get().toString().toInt()
            androidResources {
                enable = true
            }
            withHostTest {
                isIncludeAndroidResources = true
            }
            withDeviceTestBuilder {
                sourceSetTreeName = "test"
            }.configure {
                instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            }
        }
    }

    tasks.withType<KotlinJvmCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    dependencies {
        "coreLibraryDesugaring"(libs.findLibrary("android-desugarJdkLibs").get())
    }

    tasks.withType<Test>().configureEach {
        filter {
            excludeTestsMatching("*UiTest")
            excludeTestsMatching("*IntegrationTest")
            isFailOnNoMatchingTests = false
        }
    }
}
