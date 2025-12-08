plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.example.littlemonsterplaylist"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.littlemonsterplaylist"
        minSdk = 26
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    //Para retrofit y Gson
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
    implementation("com.squareup.retrofit2:converter-gson:3.0.0")

    //Adicional para el interceptor
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    //Glide y Picasso
    implementation("com.github.bumptech.glide:glide:5.0.5")
    implementation("com.squareup.picasso:picasso:2.71828")

    //Imágenes con bordes redondeados
    implementation("com.makeramen:roundedimageview:2.3.0")

    // Splash Screen
    implementation("androidx.core:core-splashscreen:1.0.1")

    //Biblioteca para videos en YouTube
    implementation("com.pierfrancescosoffritti.androidyoutubeplayer:core:13.0.0")
    implementation(libs.firebase.auth)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}