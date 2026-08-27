plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.dependency.analysis)
}

android {
    namespace = "com.example.lib"
    compileSdk = 36
    defaultConfig {
        minSdk = 24
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    jvmToolchain(17)
}
