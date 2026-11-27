plugins {
    alias(libs.plugins.testagenticaisteup.android.feature)
}

android {
    namespace = "com.example.testagenticaisteup.feature.home"
}

dependencies {
    // Feature-private data layer talks to the network through core:network (safeApiCall, @AuthenticatedClient).
    implementation(project(":core:network"))

    testImplementation(libs.okhttp.mockwebserver)
    testImplementation(libs.retrofit.kotlinx.serialization)
}
