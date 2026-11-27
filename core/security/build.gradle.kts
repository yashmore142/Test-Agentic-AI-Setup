plugins {
    alias(libs.plugins.testagenticaisteup.android.library)
    alias(libs.plugins.testagenticaisteup.android.hilt)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.example.testagenticaisteup.core.security"
}

dependencies {
    api(project(":core:common"))
    implementation(libs.androidx.datastore.preferences)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(project(":core:testing"))
}
