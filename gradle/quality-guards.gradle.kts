// Architecture + security guards. Wired into `check` from the root build.
// Plain source scanning, configuration-cache friendly (no Project access at execution time).

abstract class SourceGuardTask : DefaultTask() {
    @get:InputFiles
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val sources: ConfigurableFileCollection

    @get:Input
    abstract val rootPath: Property<String>

    @get:OutputFile
    abstract val report: RegularFileProperty

    @TaskAction
    fun verify() {
        val root = rootPath.get()
        val violations = mutableListOf<String>()
        val domainForbidden = listOf("import android.", "import retrofit2.", "import androidx.room", "import okhttp3.")
        val domainDataImport = Regex("""^import [\w.]+\.data\.""")
        val tokenAccess = Regex("""\.(accessToken|refreshToken)\b""")

        sources.files.filter {
            it.extension == "kt" || it.extension == "kts" || it.extension == "toml"
        }.forEach { file ->
            val path = file.absolutePath.removePrefix(root).replace('\\', '/')
            val isDomain = "/domain/" in path && "/src/main/" in path
            val isSecurityOrNetwork = path.startsWith("/core/security/") || path.startsWith("/core/network/")
            val isGuard = path.endsWith("quality-guards.gradle.kts") || path.startsWith("/config/")
            file.readLines().forEachIndexed { index, line ->
                val where = "$path:${index + 1}"
                if (isDomain) {
                    domainForbidden.filter { line.trimStart().startsWith(it) }
                        .forEach { violations += "$where domain must stay pure Kotlin: '${line.trim()}'" }
                    if (domainDataImport.containsMatchIn(line.trim())) {
                        violations += "$where domain must not import the data layer: '${line.trim()}'"
                    }
                }
                if (!isGuard && ("security-crypto" in line || "EncryptedSharedPreferences" in line)) {
                    violations += "$where deprecated security-crypto/EncryptedSharedPreferences is forbidden"
                }
                if (!isSecurityOrNetwork && "/src/main/" in path && tokenAccess.containsMatchIn(line)) {
                    violations += "$where auth tokens may only be read inside core:security / core:network"
                }
                if (path.endsWith(".kts") && !isGuard && Regex("""\bkapt\b""").containsMatchIn(line)) {
                    violations += "$where kapt is forbidden — use KSP"
                }
            }
        }
        report.get().asFile.writeText(violations.joinToString("\n"))
        if (violations.isNotEmpty()) {
            throw GradleException("Quality guards failed:\n" + violations.joinToString("\n") { "  - $it" })
        }
    }
}

tasks.register<SourceGuardTask>("verifyQualityGuards") {
    group = "verification"
    description =
        "Fails if domain imports Android/Retrofit/Room/data, tokens leak outside " +
        "core:security, or security-crypto/kapt is used."
    rootPath.set(rootDir.absolutePath)
    sources.from(
        fileTree(rootDir) {
            include("**/src/**/*.kt", "**/*.gradle.kts", "gradle/libs.versions.toml")
            exclude("**/build/**", "build-logic/**/build/**", ".gradle/**")
        },
    )
    report.set(layout.buildDirectory.file("reports/quality-guards.txt"))
}
