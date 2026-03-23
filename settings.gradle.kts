pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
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

rootProject.name = "Main"
include(":app")
include(":app:calculator")
include(":app:lecture_3")
include(":app:note")
include(":app:quiz")
include(":app:chuong_7_8")
include(":app:seminar_4")
include(":app:lecture_5")
include(":app:seminar_5")
include(":app:seminar_5:app_music")
include(":app:seminar_5:app_cooking")
include(":app:seminar_5:bvn")
