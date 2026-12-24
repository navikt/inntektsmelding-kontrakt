import java.text.SimpleDateFormat
import java.time.ZoneId
import java.util.Date
import java.util.TimeZone

val dateFormat =
    SimpleDateFormat("yyyy.MM.dd-HH-mm").also {
        it.timeZone = TimeZone.getTimeZone(ZoneId.of("Europe/Oslo"))
    }
val gitHash = System.getenv("GITHUB_SHA")?.takeLast(5) ?: "local-build"

group = "no.nav.sykepenger.kontrakter"
version = "${dateFormat.format(Date())}-$gitHash"

plugins {
    kotlin("jvm")
    kotlin("plugin.serialization")
    id("org.jmailen.kotlinter")
    id("maven-publish")
}

kotlin {
    jvmToolchain(25)
}

tasks {
    test {
        useJUnitPlatform()
    }
}

java {
    withSourcesJar()
}

repositories {
    mavenCentral()
    mavenNav("*")
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            pom {
                name.set("inntektsmelding-kontrakt")
                description.set("Kontrakt for utveksling av inntektsmelding i PO-Helse")
                url.set("https://github.com/navikt/inntektsmelding-kontrakt")
                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }

                scm {
                    connection.set("scm:git:https://github.com/navikt/inntektsmelding-kontrakt.git")
                    developerConnection.set("scm:git:https://github.com/navikt/inntektsmelding-kontrakt.git")
                    url.set("https://github.com/navikt/inntektsmelding-kontrakt")
                }
            }
            from(components["java"])
        }
    }
    repositories {
        mavenNav(rootProject.name)
    }
}

dependencies {
    val jacksonVersion = "3.3.1"
    val jakartaVersion = "3.1.1"
    val junitJupiterVersion = "6.1.3"
    val kotlinxSerializationVersion = "1.13.0"
    val utilsVersion = "0.10.4"

    // Trengs pga. constraints og fordi org.lz4 har blitt flyttet til at.yawk.lz4, men ktlint bruker org.lz4
    configurations.named("ktlint") {
        resolutionStrategy.dependencySubstitution {
            substitute(module("org.lz4:lz4-java"))
                .using(module("at.yawk.lz4:lz4-java:1.11.4"))
        }
    }

    constraints {
        add("ktlint", "org.lz4:lz4-java:1.11.4")
        add("ktlint", "com.google.guava:guava:33.8.0-jre")
        add("ktlint", "io.opentelemetry:opentelemetry-api:1.67.0")
    }

    implementation(platform("tools.jackson:jackson-bom:$jacksonVersion"))
    implementation("tools.jackson.core:jackson-databind")

    implementation("jakarta.validation:jakarta.validation-api:$jakartaVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:$kotlinxSerializationVersion")
    implementation("no.nav.helsearbeidsgiver:utils:$utilsVersion")

    testImplementation(testFixtures("no.nav.helsearbeidsgiver:utils:$utilsVersion"))
    testImplementation("org.junit.jupiter:junit-jupiter-api:$junitJupiterVersion")

    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:$junitJupiterVersion")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

fun RepositoryHandler.mavenNav(repo: String): MavenArtifactRepository {
    val githubPassword = project.property("githubPassword") as String
    return maven {
        setUrl("https://maven.pkg.github.com/navikt/$repo")
        credentials {
            username = "x-access-token"
            password = githubPassword
        }
    }
}
