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
    alias(libs.plugins.spotless)
    alias(libs.plugins.detekt)
}

// ---------- Quality gates ----------
apply(from = "gradle/quality-guards.gradle.kts")

spotless {
    val ktlintVersion = libs.versions.ktlint.get()
    val composeRules = libs.compose.rules.ktlint.get().toString()
    kotlin {
        target("**/*.kt")
        targetExclude("**/build/**", "**/generated/**")
        ktlint(ktlintVersion).customRuleSets(listOf(composeRules))
    }
    kotlinGradle {
        target("**/*.gradle.kts")
        targetExclude("**/build/**")
        ktlint(ktlintVersion)
    }
}

// Detekt's CLI splits --input/--config on commas too, so when the project path has a comma the sources and config
// are synced into the (comma-free, relocated) build directory first. Reported paths then point at that copy.
val detektSources =
    fileTree(rootDir) {
        include("**/src/main/kotlin/**/*.kt", "**/src/test/kotlin/**/*.kt", "**/src/androidTest/kotlin/**/*.kt")
        exclude("**/build/**")
    }
val needsDetektCopy = ',' in rootDir.absolutePath
val detektWorkDir = layout.buildDirectory.dir("detekt-input")
val syncDetektInput =
    tasks.register<Sync>("syncDetektInput") {
        from(detektSources) { into("src") }
        from("config/detekt") { into("config") }
        into(detektWorkDir)
    }

detekt {
    buildUponDefaultConfig = true
    parallel = true
    if (needsDetektCopy) {
        config.setFrom(detektWorkDir.map { it.file("config/detekt.yml") })
        source.setFrom(detektWorkDir.map { it.dir("src") })
    } else {
        config.setFrom(files("config/detekt/detekt.yml"))
        source.setFrom(detektSources)
    }
}

dependencies {
    detektPlugins(libs.compose.rules.detekt)
}

// Detekt 1.23.x embeds Kotlin 2.0.21; keep KGP's version alignment away from its classpath.
configurations.matching { it.name == "detekt" }.configureEach {
    resolutionStrategy.eachDependency {
        if (requested.group == "org.jetbrains.kotlin") useVersion("2.0.21")
    }
}

tasks.withType<io.gitlab.arturbosch.detekt.Detekt>().configureEach {
    dependsOn("verifyQualityGuards")
    if (needsDetektCopy) dependsOn(syncDetektInput)
    // Explicit report locations: the plugin's defaults are resolved before the build directory is relocated.
    val reportsDir = layout.buildDirectory.dir("reports/detekt")
    reports {
        xml.outputLocation.set(reportsDir.map { it.file("detekt.xml") })
        html.outputLocation.set(reportsDir.map { it.file("detekt.html") })
        txt.outputLocation.set(reportsDir.map { it.file("detekt.txt") })
        sarif.outputLocation.set(reportsDir.map { it.file("detekt.sarif") })
        md.outputLocation.set(reportsDir.map { it.file("detekt.md") })
    }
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
