pluginManagement {
    repositories {
        maven {
            name = "Fabric"
            url = uri("https://maven.fabricmc.net/")
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    id("dev.kikugie.stonecutter") version "0.10.1"
}

rootProject.name = "advanced-aim-assist"

// One Gradle project per Minecraft version, all built from the same src/.
// Version-specific values are in versions/<version>/gradle.properties.
stonecutter {
    create(rootProject) {
        versions("1.21.11", "26.3")
        vcsVersion = "26.3"
    }
}
