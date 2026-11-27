import com.android.build.api.dsl.LibraryExtension
import com.example.testagenticaisteup.buildlogic.configureKotlinAndroid
import com.example.testagenticaisteup.buildlogic.library
import com.example.testagenticaisteup.buildlogic.libs
import com.example.testagenticaisteup.buildlogic.pluginId
import com.example.testagenticaisteup.buildlogic.version
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) =
        with(target) {
            pluginManager.apply(libs.pluginId("android-library"))

            extensions.configure<LibraryExtension> {
                configureKotlinAndroid(this)
                defaultConfig.testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
                testOptions.targetSdk = libs.version("targetSdk").toInt()
                lint.targetSdk = libs.version("targetSdk").toInt()
                // Library keep rules shipped to consumers (applied when the app runs R8).
                val consumerRules = file("src/main/keepRules/consumer.keep")
                if (consumerRules.exists()) defaultConfig.consumerProguardFiles(consumerRules)
            }

            dependencies {
                add("testImplementation", libs.library("kotlinx-coroutines-test"))
                add("testImplementation", libs.library("truth"))
                add("testImplementation", libs.library("mockk"))
                add("testImplementation", libs.library("turbine"))
                add("androidTestImplementation", libs.library("androidx-junit"))
                add("androidTestImplementation", libs.library("androidx-test-runner"))
                add("androidTestImplementation", libs.library("truth"))
            }
        }
}
