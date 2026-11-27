import com.android.build.api.dsl.ApplicationExtension
import com.example.testagenticaisteup.buildlogic.configureKotlinAndroid
import com.example.testagenticaisteup.buildlogic.libs
import com.example.testagenticaisteup.buildlogic.pluginId
import com.example.testagenticaisteup.buildlogic.version
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) =
        with(target) {
            pluginManager.apply(libs.pluginId("android-application"))

            extensions.configure<ApplicationExtension> {
                configureKotlinAndroid(this)
                defaultConfig.targetSdk = libs.version("targetSdk").toInt()
                defaultConfig.testInstrumentationRunner =
                    "com.example.testagenticaisteup.core.testing.HiltTestRunner"
                defaultConfig.vectorDrawables.useSupportLibrary = true
                buildFeatures.buildConfig = true
            }
        }
}
