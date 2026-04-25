plugins {
  kotlin("jvm")
  id("com.google.devtools.ksp") version "2.3.0"
}

repositories {
  mavenCentral()
}

dependencies {
  implementation(project(":annotation"))

  implementation("com.google.guava:guava:33.6.0-jre")
  implementation("com.google.devtools.ksp:symbol-processing-api:1.6.20-1.0.5")
  implementation(kotlin("reflect"))
}
