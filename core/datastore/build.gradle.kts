plugins {
    alias(libs.plugins.testagenticaisteup.android.library)
    alias(libs.plugins.testagenticaisteup.android.hilt)
}

android {
    namespace = "com.example.testagenticaisteup.core.datastore"
}

dependencies {
    api(project(":core:model"))
    api(libs.androidx.datastore.preferences)
    implementation(project(":core:common"))
    implementation(libs.kotlinx.coroutines.android)
}
