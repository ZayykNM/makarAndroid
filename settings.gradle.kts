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

rootProject.name = "MakarovApp"
include(":app")
include(":p01firstproject")
include(":p02")
include(":p03")
include(":p05")
include(":p06")
include(":p07")
include(":app:p08")
include(":app:p082")
include(":l08")
include(":p09")
include(":p10")
include(":p11")
include(":p12")
include(":p13")
include(":p14morsetrainer")
