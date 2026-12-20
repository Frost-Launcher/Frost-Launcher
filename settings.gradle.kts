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
        mavenLocal()
        maven { url = uri("https://jitpack.io") }
        flatDir {
            dirs("Hyper_Launcher_v3/libs")
        }
    }
}

rootProject.name = "FrostLauncher"

include(":app")
include(":Hyper_Launcher_v3")
include(":forge_installer")
include(":NoBlocklist")
include(":glfw:jni_bindings")
include(":mojoexec:jni_bindings")
include(":sdl:jni_bindings")
include(":ColorPicker")

project(":Hyper_Launcher_v3").projectDir = file("Hyper_Launcher_v3")
