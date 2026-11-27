plugins {
    alias(libs.plugins.testagenticaisteup.android.library.compose)
}

android {
    namespace = "com.example.testagenticaisteup.core.ui"
}

dependencies {
    api(project(":core:designsystem"))
    api(project(":core:common"))
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.kotlinx.collections.immutable)

    testImplementation(libs.robolectric)
    testImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
