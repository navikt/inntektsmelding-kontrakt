rootProject.name = "inntektsmelding-kontrakt"

pluginManagement {
    plugins {
        val kotlinVersion = "2.5.0"
        val kotlinterVersion = "6.0.0"

        kotlin("jvm") version kotlinVersion
        kotlin("plugin.serialization") version kotlinVersion
        id("org.jmailen.kotlinter") version kotlinterVersion
        id("maven-publish")
    }
}
