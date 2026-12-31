pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://api.xposed.info/")
        // EzXHelper 用的是 JitPack 坐标 com.github.kyuubiran:EzXHelper
        maven("https://jitpack.io")
    }
}

rootProject.name = "MIUI IME"
include(":app")
