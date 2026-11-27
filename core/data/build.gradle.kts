plugins {
    alias(libs.plugins.testagenticaisteup.android.library)
    alias(libs.plugins.testagenticaisteup.android.hilt)
}

android {
    namespace = "com.example.testagenticaisteup.core.data"
}

dependencies {
    api(project(":core:domain"))
    implementation(project(":core:common"))
    implementation(project(":core:network"))
    implementation(project(":core:database"))
    implementation(project(":core:datastore"))
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(project(":core:testing"))
}
