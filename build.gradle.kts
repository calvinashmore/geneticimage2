plugins {
  kotlin("jvm") version "2.3.0"
  id("com.google.devtools.ksp") version "2.3.0"
//  id("com.google.protobuf") //version "0.10.0"
//  id("kotlinx-serialization")
}

group = "GeneticImage"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

dependencies {
  testImplementation(kotlin("test"))
//  implementation("com.google.dagger:dagger-compiler:2.51.1")
//  ksp("com.google.dagger:dagger-compiler:2.51.1")
  implementation(kotlin("reflect"))

//  implementation("org.jetbrains.kotlin:kotlin-reflect:2.1.10")

  implementation("com.google.guava:guava:33.6.0-jre")

//  implementation("com.google.devtools.ksp:symbol-processing-api:1.6.20-1.0.5")

//  ksp("com.squareup.moshi:moshi-kotlin-codegen:1.15.2")

//  implementation(project(":ksp"))
//  ksp(project(":ksp"))
  implementation(project(":annotation"))
  ksp(project(":processor"))
}

tasks.test {
  useJUnitPlatform()
}

kotlin {
  jvmToolchain(23)
//
//  sourceSets {
//
//    sourceSets.main {
//      kotlin.srcDir("build/generated/ksp/main/kotlin")
//    }
//    sourceSets.test {
//      kotlin.srcDir("build/generated/ksp/test/kotlin")
//    }
//  }
}
