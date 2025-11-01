// =========================================================
// CORRECCIÓN: build.gradle.kts (Module: app)
// =========================================================

plugins {
    // Mantenemos solo una forma de declarar el plugin de aplicación de Android.
    alias(libs.plugins.android.application)

    // Si necesitas Kotlin, asegúrate de que también esté aquí:
    // alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.footballapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.footballapp"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        
        // Clave de la API (más seguro que en el código fuente)
        buildConfigField("String", "API_KEY", "\"d9d99a162ad340d0b12128142880810f\"")

    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    
    buildFeatures {
        buildConfig = true
    }

    // Configuración de Java y Desugaring (CORREGIDA)
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
        isCoreLibraryDesugaringEnabled = true
    }
}

dependencies {

    // Dependencias existentes del proyecto
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)

    // CORRECCIÓN CLAVE: El error de 'layout_constraintStart_toBottomOf'
    // se resuelve con esta dependencia explícita de ConstraintLayout.
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // --- Dependencias de la API ---

    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // Glide
    implementation("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor("com.github.bumptech.glide:compiler:4.16.0")

    // UI
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")

    // Desugaring
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")
}
