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

val localHawkNet = file("../hawk-net")
if (localHawkNet.exists()) {
    includeBuild(localHawkNet) {
        dependencySubstitution {
            substitute(module("com.github.FRC2713.hawk-net:hawk-net")).using(project(":hawk-net"))
        }
    }
}
