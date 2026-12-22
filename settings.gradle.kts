pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // PICO Spatial SDK artifacts are published to ByteDance's public Maven repo.
        // TODO(teammate): confirm against the Android Studio Spatial template on first build.
        maven { url = uri("https://artifact.bytedance.com/repository/Volcengine") }
    }
}
rootProject.name = "ProofPipe"
include(":app")
