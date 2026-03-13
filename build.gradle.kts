
plugins {
    kotlin("jvm") version "2.3.0"
//    kotlin("multiplatform") version "2.1.10"
//    id("com.google.devtools.ksp") version "2.1.10-1.0.31"
    id("com.google.devtools.ksp") version "2.3.0"
}

group = "GeneticImage"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("com.google.dagger:dagger-compiler:2.51.1")
    ksp("com.google.dagger:dagger-compiler:2.51.1")
    implementation(kotlin("reflect"))
    implementation("org.jetbrains.kotlin:kotlin-reflect:2.1.10")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(23)
}
