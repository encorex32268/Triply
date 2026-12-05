import com.lihan.triply.convention.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class CmpLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.lihan.triply.convention.kmp.library")
                apply("org.jetbrains.kotlin.plugin.compose")
                apply("org.jetbrains.compose")
            }

            dependencies {
                "commonMainImplementation"(libs.findLibrary("compose-runtime").get())
                "commonMainImplementation"(libs.findLibrary("compose-ui").get())
                "commonMainImplementation"(libs.findLibrary("compose-foundation").get())
                "commonMainImplementation"(libs.findLibrary("compose-material3").get())
                "commonMainImplementation"(libs.findLibrary("compose-material-icons-core").get())
                "commonMainImplementation"(libs.findLibrary("compose-uiToolingPreview").get())

                "androidMainImplementation"(libs.findLibrary("compose-uiToolingPreview").get())
                "androidMainImplementation"(libs.findLibrary("compose-uiTooling").get())
                "androidRuntimeClasspath"(libs.findLibrary("compose-uiTooling").get())
            }
        }
    }
}
