// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.google.devtools.ksp) apply false
  alias(libs.plugins.secrets) apply false
  alias(libs.plugins.google.services) apply false
}

run {
  val keystoreFile = rootProject.file("debug.keystore")
  val base64File = rootProject.file("debug.keystore.base64")
  if (!keystoreFile.exists() && base64File.exists()) {
    val decoded = java.util.Base64.getMimeDecoder().decode(base64File.readText())
    keystoreFile.writeBytes(decoded)
  }
  val envExampleFile = rootProject.file(".env.example")
  if (!envExampleFile.exists()) {
    envExampleFile.writeText("# GEMINI_API_KEY=\n")
  }
}
