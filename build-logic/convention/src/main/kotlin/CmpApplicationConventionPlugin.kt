import com.lihan.triply.convention.configureAndroidLibraryTarget
import com.lihan.triply.convention.configureIosTargets
import com.lihan.triply.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class CmpApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.android.kotlin.multiplatform.library")
                apply("org.jetbrains.kotlin.multiplatform")
                apply("org.jetbrains.compose")
                apply("org.jetbrains.kotlin.plugin.compose")
                apply("org.jetbrains.kotlin.plugin.serialization")
            }

            configureAndroidLibraryTarget()
            configureIosTargets(frameworkBaseName = "ComposeApp", isStatic = true)

            extensions.configure<KotlinMultiplatformExtension> {
                applyDefaultHierarchyTemplate()
            }

            dependencies {
                "androidMainImplementation"(libs.findLibrary("compose-uiToolingPreview").get())
                "androidMainImplementation"(libs.findLibrary("compose-uiTooling").get())
                "androidRuntimeClasspath"(libs.findLibrary("compose-uiTooling").get())
            }
        }
    }
}
