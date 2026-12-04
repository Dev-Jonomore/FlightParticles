plugins {
    id("java-library")
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven {
        name = "eldonexus"
        url = uri("https://eldonexus.de/repository/maven-public/")
    }
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3-pre-2.build.0-alpha")
    compileOnly("net.luckperms:api:5.5")
    compileOnly("net.strokkur.commands:annotations-paper:2.3.1")
    annotationProcessor("net.strokkur.commands:processor-paper:2.3.1")

    // self-docs (from PlumRoots): writes plugins/FlightParticles/docs.json for staff.ploomsy.net.
    // Kept as a jar in libs/ and unpacked into ours below; rebuild it there with ./gradlew :self-docs:jar.
    implementation(files("libs/self-docs-1.0.jar"))

    // PermissionsDeclaredTest: every permission the code checks is declared in plugin.yml.
    testImplementation(files("libs/self-docs-1.0-test-fixtures.jar"))
    testImplementation("io.papermc.paper:paper-api:26.3-pre-2.build.0-alpha")
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

tasks {
    // No Shadow here: the only bundled library is self-docs, so its classes are copied straight in.
    jar {
        from(zipTree("libs/self-docs-1.0.jar")) { exclude("META-INF/**") }
    }

    test {
        useJUnitPlatform()
    }

    runServer {
        minecraftVersion("26.3")
        jvmArgs("-Xms2G", "-Xmx2G")
        downloadPlugins {
            url("https://download.luckperms.net/1672/bukkit/loader/LuckPerms-Bukkit-5.5.85.jar")
        }
    }

    processResources {
        val props = mapOf("version" to version, "description" to project.description)
        // Declared as inputs so a changed version or description re-expands plugin.yml
        inputs.properties(props)
        filesMatching("plugin.yml") {
            expand(props)
        }
    }
}
