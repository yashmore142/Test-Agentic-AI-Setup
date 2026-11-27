// Top-level build file. Plugins are declared here (apply false) so convention plugins in
// build-logic can apply them by id from a shared classloader.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.room) apply false
}

// Kotlin passes `-Xfriend-paths` as a comma-separated list. If the project lives under a directory whose path
// contains a comma (e.g. "Compose and KMP, CMP/"), test compilations lose access to `internal` declarations.
// Work around it by moving build outputs to a comma-free location. No-op once the project path has no comma.
if (',' in rootDir.absolutePath) {
    val buildRoot = File(gradle.gradleUserHomeDir, "project-builds/${rootDir.name}")
    allprojects {
        val relative = path.removePrefix(":").replace(':', '/').ifEmpty { "_root" }
        layout.buildDirectory.set(File(buildRoot, relative))
    }
}
