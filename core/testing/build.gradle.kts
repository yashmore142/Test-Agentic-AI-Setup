plugins {
    alias(libs.plugins.testagenticaisteup.android.library)
}

android {
    namespace = "com.example.testagenticaisteup.core.testing"
}

dependencies {
    api(project(":core:common"))
    api(project(":core:model"))
    api(project(":core:domain"))
    api(project(":core:security"))
    api(libs.junit)
    api(libs.kotlinx.coroutines.test)
    api(libs.turbine)
    api(libs.truth)
    api(libs.hilt.android.testing)
    api(libs.androidx.test.runner)
    api(libs.androidx.test.core)
}
