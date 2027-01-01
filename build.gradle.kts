plugins {
    alias(libs.plugins.paperPlugin)
}

group = "net.okocraft.biomelocations"
version = "1.4"

repositories {
    mavenCentral()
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

tasks.processResources {
    // The loader downloads the same Configurate version that the plugin is compiled against.
    val configurateVersion = libs.versions.configurate.get()
    inputs.property("configurateVersion", configurateVersion)
    filesMatching("configurate-yaml-version.txt") {
        expand("version" to configurateVersion)
    }
}
