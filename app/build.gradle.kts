// 1. ADICIONE O PLUGIN DO KSP AQUI NO TOPO
// O KSP é o substituto moderno e mais rápido do 'kapt'
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp") version "1.9.23-1.0.19" // Adicione esta linha
}

android {
    namespace = "com.example.room_datalayer"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.room_datalayer"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    compileOptions {
        // Para Room, o Java 17 é recomendado. O Java 11 funciona, mas o 17 é mais moderno.
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        // O jvmTarget deve corresponder à compatibilidade do Java.
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
        viewBinding = true
    }
    // O composeOptions é necessário para usar o compilador do Kotlin para o Compose
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.11" // Verifique a versão compatível com seu Kotlin
    }
}

// Mova as declarações de versão para o topo do arquivo, fora de qualquer bloco.
val roomVersion = "2.6.1"
val lifecycleVersion = "2.8.0"

dependencies {

    // Dependências do Room - AGORA USANDO KSP
    implementation("androidx.room:room-runtime:$roomVersion")
    implementation("androidx.room:room-ktx:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")

    // Dependências do Lifecycle (ViewModel, etc.)
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:$lifecycleVersion")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:$lifecycleVersion")

    // Dependências Padrão do Projeto
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    // Dependências de Teste
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
