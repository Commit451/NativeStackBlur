plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLibrary) apply false
    // Select the compiler used by AGP's built-in Kotlin without applying kotlin-android.
    alias(libs.plugins.kotlinJvm) apply false
    alias(libs.plugins.mavenPublish) apply false
}

tasks.register<Delete>("clean") {
    delete(layout.buildDirectory)
}
