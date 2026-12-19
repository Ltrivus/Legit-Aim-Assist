import net.fabricmc.loom.api.LoomGradleExtensionAPI

plugins {
    `java-library`
    alias(libs.plugins.fabric.loom) apply false
    alias(libs.plugins.fabric.loom.remap) apply false
}

val minecraftVersion = stonecutter.current.version
val obfuscated = stonecutter.eval(minecraftVersion, "<26.1")
val javaRelease = (property("java_version") as String).toInt()

stonecutter {
    replacements.string(obfuscated) {
        replace("meteordevelopment.meteorclient.utils.player.SwingMode.Both.attackSwing(", "mc.player.swing(")
    }
}

apply(plugin = if (obfuscated) "net.fabricmc.fabric-loom-remap" else "net.fabricmc.fabric-loom")

base {
    archivesName = property("archives_base_name") as String
}
version = "${libs.versions.mod.version.get()}+mc$minecraftVersion"
group = property("maven_group") as String

repositories {
    maven {
        name = "meteor-maven"
        url = uri("https://maven.meteordev.org/releases")
    }
    maven {
        name = "meteor-maven-snapshots"
        url = uri("https://maven.meteordev.org/snapshots")
    }
}

dependencies {
    val mod = if (obfuscated) "modImplementation" else "implementation"

    "minecraft"("com.mojang:minecraft:$minecraftVersion")
    if (obfuscated) "mappings"(project.the<LoomGradleExtensionAPI>().officialMojangMappings())
    mod("net.fabricmc:fabric-loader:${property("fabric_loader")}")
    mod("meteordevelopment:meteor-client:$minecraftVersion-SNAPSHOT")
}

tasks {
    processResources {
        val propertyMap = mapOf(
            "version" to project.version,
            "mc_version" to project.property("minecraft_range"),
            "java_version" to javaRelease
        )

        inputs.properties(propertyMap)

        filteringCharset = "UTF-8"

        filesMatching("fabric.mod.json") {
            expand(propertyMap)
        }
    }

    jar {
        inputs.property("archivesName", project.base.archivesName.get())

        from(rootProject.file("LICENSE")) {
            rename { "${it}_${inputs.properties["archivesName"]}" }
        }
    }

    withType<JavaCompile> {
        options.encoding = "UTF-8"
        options.release = javaRelease
        options.compilerArgs.add("-Xlint:deprecation")
        options.compilerArgs.add("-Xlint:unchecked")
    }
}

java {
    sourceCompatibility = JavaVersion.toVersion(javaRelease)
    targetCompatibility = JavaVersion.toVersion(javaRelease)
}
