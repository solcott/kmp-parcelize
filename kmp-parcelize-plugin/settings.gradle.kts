pluginManagement {
  // Add repositories required for build-settings-logic
  repositories { gradlePluginPortal() }

  includeBuild("../build-settings-logic")
  // build-logic is deliberately not included: its plugins put the Kotlin Gradle Plugin on this
  // build's classpath, and `kotlin-dsl` would then compile with that Kotlin version instead of
  // Gradle's embedded one.
}

plugins { id("kmpparcelizesettings") }

rootProject.name = "kmp-parcelize-plugin"

val customPropsFile = file("../gradle.properties")

if (customPropsFile.exists()) {
  val props = java.util.Properties()
  customPropsFile.inputStream().use { props.load(it) }
  props.forEach { (key, value) -> gradle.extra[key.toString()] = value }
} else {
  println("../gradle.properties not found")
}
