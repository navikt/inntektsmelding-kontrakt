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

kotlin {
    jvmToolchain(25)
}

plugins {
    kotlin("jvm") version "2.5.0"
    java
    id("maven-publish")
}

dependencies {
    val jacksonVersion = "3.3.1"
    val jakartaVersion = "3.1.1"
    val junitJupiterVersion = "6.1.3"

    implementation(platform("tools.jackson:jackson-bom:$jacksonVersion"))
    implementation("tools.jackson.core:jackson-databind")

    implementation("jakarta.validation:jakarta.validation-api:$jakartaVersion")

    testImplementation("org.junit.jupiter:junit-jupiter-api:$junitJupiterVersion")

    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:$junitJupiterVersion")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

repositories {
    mavenCentral()
}

configure<PublishingExtension> {
    repositories {
        maven {
            url = uri("https://maven.pkg.github.com/navikt/inntektsmelding-kontrakt")
            credentials {
                username = System.getenv("GITHUB_USERNAME")
                password = System.getenv("GITHUB_PASSWORD")
            }
        }
    }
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
}

tasks.test {
    useJUnitPlatform()
}
