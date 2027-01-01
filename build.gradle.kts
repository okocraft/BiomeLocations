plugins {
    alias(libs.plugins.paperPlugin)
}

group = "net.okocraft.biomelocations"
version = "1.4"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") {
        content {
            includeGroup("org.geysermc.configurate")
        }
    }
}

paperPlugin {
    paper(libs.paper.api)
    paperDescriptor()
    jarName = "BiomeLocations-${project.version}"
}

dependencies {
    compileOnly(libs.configurate.yaml)

    implementation(libs.codec4j.io.gson) {
        exclude("com.google.code.gson", "gson")
    }
    implementation(libs.codec4j.io.gzip)
    implementation(libs.mcmsgdef)
}

tasks.shadowJar {
    minimize()
}
