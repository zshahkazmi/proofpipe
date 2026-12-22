plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.proofpipe"
    // TODO(teammate): set compile/target/min SDK from the Spatial template
    // (PICO OS 6 / Android platform 35 in current samples).
    compileSdk = 35

    defaultConfig {
        applicationId = "com.proofpipe"
        minSdk = 35
        targetSdk = 35
        versionCode = 1
        versionName = "0.1.0"
    }

    buildFeatures { compose = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    // PICO Spatial SDK: official docs recommend at least Core + UI modules.
    implementation(libs.spatial.core)
    implementation(libs.spatial.ui.platform)
    implementation(libs.spatial.ui.foundation)
    implementation(libs.spatial.ui.design)
    implementation(libs.spatial.foundation)
    // Sense/Tracking are optional; ProofPipe MVP does not need anchors or hand tracking yet.
    // implementation(libs.spatial.sense)
    // implementation(libs.spatial.tracking)
    testImplementation(libs.junit)
}
