plugins {
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidLibrary) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    id("com.google.devtools.ksp") version "2.1.21-2.0.2" apply false
}

allprojects {
    configurations.all {
        resolutionStrategy {
            force("com.google.guava:guava:32.1.3-jre")
            force("com.google.guava:listenablefuture:1.0")
            force("org.hamcrest:hamcrest-core:2.2")
        }
    }
}