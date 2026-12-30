import java.util.Properties

// ==========================================
// PLUGINS
// ==========================================

plugins {
    alias(libs.plugins.android.application)
}

// ==========================================
// READ LOCAL.PROPERTIES
// ==========================================

val localProperties = Properties()

val localPropertiesFile = rootProject.file("local.properties")

if (localPropertiesFile.exists()) {
    localPropertiesFile.inputStream().use {
        localProperties.load(it)
    }
}

val reqresApiKey = localProperties.getProperty(
    "REQRES_API_KEY",
    ""
)

// ==========================================
// ANDROID CONFIGURATION
// ==========================================

android {

    namespace = "com.example.suitassigment"

    compileSdk {
        version = release(37)
    }

    defaultConfig {

        applicationId = "com.example.suitassigment"

        minSdk = 21
        targetSdk = 34

        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"

        // API KEY REQRES
        buildConfigField(
            "String",
            "REQRES_API_KEY",
            "\"$reqresApiKey\""
        )
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf(
                    "androidx.**",
                    "kotlin.**",
                    "kotlinx.**"
                )
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}

// ==========================================
// DEPENDENCIES
// ==========================================

dependencies {

    // Default Android Dependencies
    implementation("androidx.activity:activity-ktx:1.10.1")
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)

    testImplementation(libs.junit)

    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    // Retrofit & JSON
    implementation("com.squareup.retrofit2:retrofit:2.11.0")
    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // Kotlin Coroutine
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")

    // RecyclerView
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Swipe Refresh
    implementation("androidx.swiperefreshlayout:swiperefreshlayout:1.2.0")

    // Glide
    implementation("com.github.bumptech.glide:glide:4.16.0")
}