plugins {
    `kotlin-dsl`
    `maven-publish`
}

repositories {
    mavenCentral()
}

dependencies {}

gradlePlugin {
    plugins {
        create("sass") {
            id = "net.perfectdreams.sasstask"
            implementationClass = "net.perfectdreams.sasstask.SassTaskPlugin"
        }
    }
}

publishing {
    repositories {
        maven {
            name = "PerfectDreams"
            url = uri("https://repo.perfectdreams.net/")
            credentials(PasswordCredentials::class)
        }
    }
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(21)
}