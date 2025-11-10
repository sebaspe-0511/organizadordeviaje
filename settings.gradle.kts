pluginManagement {
    plugins {
        id("org.jetbrains.kotlin.android") version "1.9.0"
        id("com.android.application") version "8.1.0"
        id("org.jetbrains.kotlin.plugin.compose") version "1.5.0"
    }
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "organizadorviajes"
include(":app")
 