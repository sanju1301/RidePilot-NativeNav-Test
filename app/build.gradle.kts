plugins { id("com.android.application") }
android {
 namespace = "com.ridepilot.navtest"
 compileSdk = 36
 defaultConfig {
  applicationId = "com.ridepilot.navtest"
  minSdk = 26
  targetSdk = 36
  versionCode = 1
  versionName = "0.1"
  manifestPlaceholders["MAPS_API_KEY"] = providers.gradleProperty("mapsApiKey").orElse("").get()
 }
 compileOptions {
  sourceCompatibility = JavaVersion.VERSION_17
  targetCompatibility = JavaVersion.VERSION_17
  isCoreLibraryDesugaringEnabled = true
 }
}
dependencies {
 implementation("com.google.android.libraries.navigation:navigation:8.1.0")
 implementation("androidx.appcompat:appcompat:1.7.1")
 coreLibraryDesugaring("com.android.tools:desugar_jdk_libs_nio:2.1.5")
}
configurations.configureEach { exclude(group="com.google.android.gms", module="play-services-maps") }
