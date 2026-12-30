pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\.android.*")
                includeGroupByRegex("com\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ProjectNova"

include(":app")
include(":core")
include(":domain")
include(":data")
include(":playback")
include(":audio-dsp")
include(":feature-home")
include(":feature-library")
include(":feature-player")
include(":feature-playlists")
include(":feature-lyrics")
include(":feature-canvas")
include(":feature-audio-studio")
include(":feature-statistics")
include(":feature-settings")
include(":testing")
