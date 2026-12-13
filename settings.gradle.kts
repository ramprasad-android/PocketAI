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
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "PocketAI"
include(":app")
include(":core:common")
include(":core:network")
include(":core:database")
include(":core:datastore")
include(":core:model")
include(":core:designsystem")
include(":feature:chat")
include(":feature:history")
include(":feature:settings")
include(":feature:tools")
include(":build-logic")
include(":data")
include(":core:domain")
include(":data:chat")
include(":core:security")
include(":feature:login")
include(":baselineprofile")
include(":benchmark")
include(":microbenchmark")
