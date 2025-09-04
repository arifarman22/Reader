
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.reader"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.reader"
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
    buildFeatures {
        dataBinding = true // Enables Data Binding
        viewBinding = true // Enables View Binding
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    implementation (libs.androidx.core.ktx)
    //noinspection GradleDependency
    implementation ("androidx.appcompat:appcompat:1.7.1")
    implementation (libs.material)
    implementation ("androidx.constraintlayout:constraintlayout:2.2.1")

    // Firebase
    implementation ("com.google.firebase:firebase-auth-ktx:23.2.1")
    implementation ("com.google.firebase:firebase-database-ktx:20.3.1")

    // WebView
    implementation ("androidx.webkit:webkit:1.14.0")

    // Image loading
    implementation ("com.github.bumptech.glide:glide:4.16.0")
    annotationProcessor ("com.github.bumptech.glide:compiler:4.16.0")

    // Circular ImageView
    implementation ("de.hdodenhof:circleimageview:3.1.0")
}