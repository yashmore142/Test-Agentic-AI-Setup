import com.android.build.api.dsl.ApplicationExtension
import com.example.testagenticaisteup.buildlogic.configureAndroidCompose
import com.example.testagenticaisteup.buildlogic.libs
import com.example.testagenticaisteup.buildlogic.pluginId
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

class AndroidApplicationComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) =
        with(target) {
            pluginManager.apply(libs.pluginId("android-application"))
            configureAndroidCompose(extensions.getByType<ApplicationExtension>())
        }
}
