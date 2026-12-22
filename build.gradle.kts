// Top-level build file. Plugin versions are managed in gradle/libs.versions.toml.
// TODO(teammate): generate/confirm plugin versions from the PICO Spatial
// WindowContainer template in Android Studio (PICO Spatial Plugin) before first build.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
