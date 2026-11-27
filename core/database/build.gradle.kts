plugins {
    alias(libs.plugins.testagenticaisteup.android.library)
    alias(libs.plugins.testagenticaisteup.android.hilt)
    alias(libs.plugins.testagenticaisteup.android.room)
}

android {
    namespace = "com.example.testagenticaisteup.core.database"
}

dependencies {
    api(project(":core:common"))
    implementation(libs.kotlinx.coroutines.android)
}
