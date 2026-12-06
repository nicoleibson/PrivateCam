plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.compose.compiler)
  alias(libs.plugins.kotlin.serialization)
}

android {
  namespace = "com.privatecam"
  compileSdk = 36
  defaultConfig {
    applicationId = "com.privatecam"
    minSdk = 21
    targetSdk = 36
    versionCode = 1
    versionName = "1.0"
  }

  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
  }

  packaging {
    resources {
      excludes += "/META-INF/{AL2.0,LGPL2.1}"
    }
  }

  buildFeatures {
    compose = true
    aidl = false
    buildConfig = false
    shaders = false
  }
}

kotlin {
  jvmToolchain(17)
}

dependencies {
  val composeBom = platform("androidx.compose:compose-bom:2024.05.00")
  implementation(composeBom)
  androidTestImplementation(composeBom)

  // Core Android dependencies
  implementation("androidx.core:core-ktx:1.13.0")
  implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.0")

  // Compose
  implementation("androidx.compose.ui:ui:2024.05.00")
  implementation("androidx.compose.material3:material3:2024.05.00")
  implementation("androidx.compose.ui:ui-tooling-preview:2024.05.00")
  debugImplementation("androidx.compose.ui:ui-tooling:2024.05.00")

  // CameraX
  val camerax_version = "1.3.0"
  implementation("androidx.camera:camera-view:$camerax_version")
  implementation("androidx.camera:camera-core:$camerax_version")
  implementation("androidx.camera:camera-lifecycle:$camerax_version")
  implementation("androidx.camera:camera2:$camerax_version")

  // Camera X integrations
  implementation("androidx.camera:xml:$camerax_version")
}