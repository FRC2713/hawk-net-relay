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
        maven("https://jitpack.io")
    }
}

rootProject.name = "hawk-net-relay"
include(":app")

// hawk-net is a monorepo: its Gradle build lives in `android/`. Point at another checkout
// (for example a git worktree) with `-PhawkNetDir=/path/to/hawk-net`.
val hawkNetDir = providers.gradleProperty("hawkNetDir").orNull ?: "../hawk-net"
val localHawkNet = file("$hawkNetDir/android")
if (localHawkNet.resolve("settings.gradle.kts").exists()) {
    includeBuild(localHawkNet) {
        dependencySubstitution {
            substitute(module("com.github.FRC2713.hawk-net:hawk-net")).using(project(":hawk-net"))
        }
    }
}
