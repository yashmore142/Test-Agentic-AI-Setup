import com.example.testagenticaisteup.buildlogic.library
import com.example.testagenticaisteup.buildlogic.libs
import com.example.testagenticaisteup.buildlogic.pluginId
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.project

/** A feature module: library + compose + hilt + serialization, wired to the shared core modules. */
class AndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) =
        with(target) {
            pluginManager.apply("testagenticaisteup.android.library.compose")
            pluginManager.apply("testagenticaisteup.android.hilt")
            pluginManager.apply(libs.pluginId("kotlin-serialization"))

            dependencies {
                add("implementation", project(":core:domain"))
                add("implementation", project(":core:model"))
                add("implementation", project(":core:common"))
                add("implementation", project(":core:designsystem"))
                add("implementation", project(":core:ui"))

                add("implementation", libs.library("androidx-lifecycle-runtime-compose"))
                add("implementation", libs.library("androidx-lifecycle-viewmodel-compose"))
                add("implementation", libs.library("androidx-hilt-navigation-compose"))
                add("implementation", libs.library("androidx-hilt-lifecycle-viewmodel-compose"))
                add("implementation", libs.library("androidx-navigation-compose"))
                add("implementation", libs.library("kotlinx-serialization-json"))
                add("implementation", libs.library("kotlinx-collections-immutable"))

                add("testImplementation", project(":core:testing"))
                add("testImplementation", libs.library("robolectric"))
                add("testImplementation", libs.library("androidx-compose-ui-test-junit4"))
                add("debugImplementation", libs.library("androidx-compose-ui-test-manifest"))
                add("androidTestImplementation", project(":core:testing"))
                add("androidTestImplementation", libs.library("androidx-compose-ui-test-junit4"))
            }
        }
}
