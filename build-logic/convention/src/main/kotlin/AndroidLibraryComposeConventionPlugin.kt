import com.android.build.api.dsl.LibraryExtension
import com.example.testagenticaisteup.buildlogic.configureAndroidCompose
import com.example.testagenticaisteup.buildlogic.libs
import com.example.testagenticaisteup.buildlogic.pluginId
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType

class AndroidLibraryComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) =
        with(target) {
            pluginManager.apply("testagenticaisteup.android.library")
            configureAndroidCompose(extensions.getByType<LibraryExtension>())
        }
}
