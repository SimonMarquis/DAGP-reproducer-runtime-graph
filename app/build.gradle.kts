plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.dependency.analysis)
}

android {
    namespace = "com.example.dagp_reproducer_runtime_graph"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.example.dagp_reproducer_runtime_graph"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    testImplementation(libs.junit)
    testImplementation(libs.androidx.test.core)
    testReleaseImplementation(project(":lib"))
    debugImplementation(libs.venom)
}
