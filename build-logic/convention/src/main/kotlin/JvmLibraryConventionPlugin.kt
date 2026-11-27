import com.example.testagenticaisteup.buildlogic.configureKotlinJvm
import com.example.testagenticaisteup.buildlogic.library
import com.example.testagenticaisteup.buildlogic.libs
import com.example.testagenticaisteup.buildlogic.pluginId
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/** Pure Kotlin/JVM module — no Android. */
class JvmLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) =
        with(target) {
            pluginManager.apply(libs.pluginId("kotlin-jvm"))
            configureKotlinJvm()
            dependencies {
                add("testImplementation", libs.library("junit"))
                add("testImplementation", libs.library("truth"))
                add("testImplementation", libs.library("kotlinx-coroutines-test"))
                add("testImplementation", libs.library("turbine"))
                add("testImplementation", libs.library("mockk"))
            }
        }
}
