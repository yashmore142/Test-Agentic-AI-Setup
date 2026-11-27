import java.util.Properties

plugins {
    alias(libs.plugins.testagenticaisteup.android.library)
    alias(libs.plugins.testagenticaisteup.android.hilt)
    alias(libs.plugins.kotlin.serialization)
}

// Base URL from local.properties (`api.base.url`) or the API_BASE_URL env var (CI); never hard-code secrets.
val baseUrl: String =
    providers.environmentVariable("API_BASE_URL").orNull
        ?: rootProject.file("local.properties").takeIf { it.exists() }
            ?.let { file -> Properties().apply { file.inputStream().use(::load) }.getProperty("api.base.url") }
        ?: "https://example.com/"

android {
    namespace = "com.example.testagenticaisteup.core.network"
    buildFeatures.buildConfig = true
    defaultConfig {
        buildConfigField("String", "BASE_URL", "\"$baseUrl\"")
    }
}

dependencies {
    api(project(":core:common"))
    api(libs.retrofit.core)
    api(libs.kotlinx.serialization.json)
    api(platform(libs.okhttp.bom))
    api(libs.okhttp)
    implementation(project(":core:security"))
    implementation(libs.retrofit.kotlinx.serialization)
    implementation(libs.okhttp.logging.interceptor)
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(project(":core:testing"))
    testImplementation(libs.okhttp.mockwebserver)
}
