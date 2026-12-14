plugins {
    kotlin("multiplatform") version "2.0.21"
    `maven-publish`
}

group = "com.dinilmusick.ultrstarmada"
version = "0.2.0"

repositories {
    mavenCentral()
    val gprUser = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
    val gprKey = project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
    for (repo in listOf("GutKMP", "KrnlKMP", "FrnlKMP", "KloksKMP", "FloksKMP")) {
        maven {
            url = uri("https://maven.pkg.github.com/dinilmusick/$repo")
            credentials {
                username = gprUser
                password = gprKey
            }
        }
    }
}

kotlin {
    jvmToolchain(17)
    jvm()
    iosArm64()
    iosSimulatorArm64()
    iosX64()

    sourceSets {
        val commonMain by getting {
            dependencies {
                api("com.dinilmusick.ultrstarmada:gut-kmp:0.2.0")
                api("com.dinilmusick.ultrstarmada:krnl-kmp:0.2.0")
                api("com.dinilmusick.ultrstarmada:frnl-kmp:0.2.0")
                api("com.dinilmusick.ultrstarmada:kloks-kmp:0.2.0")
                api("com.dinilmusick.ultrstarmada:floks-kmp:0.2.0")
            }
        }
        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}

publishing {
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/dinilmusick/SkipoKMP")
            credentials {
                username = project.findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
                password = project.findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
            }
        }
    }
}
