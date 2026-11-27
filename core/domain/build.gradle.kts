plugins {
    alias(libs.plugins.testagenticaisteup.jvm.library)
}

dependencies {
    api(project(":core:model"))
    api(project(":core:common"))
    api(libs.kotlinx.coroutines.core)
    implementation(libs.javax.inject)
}
