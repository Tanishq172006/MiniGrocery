plugins {
    alias(libs.plugins.android.application)

}

android {

    namespace = "com.example.minigrocery"

    compileSdk = 36

    defaultConfig {

        applicationId = "com.example.minigrocery"

        minSdk = 24

        targetSdk = 36

        versionCode = 1

        versionName = "1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {

        release {

            isMinifyEnabled = false

            proguardFiles(
                getDefaultProguardFile(
                    "proguard-android-optimize.txt"
                ),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {

        sourceCompatibility =
            JavaVersion.VERSION_11

        targetCompatibility =
            JavaVersion.VERSION_11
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

    implementation(libs.androidx.fragment)

    implementation(libs.androidx.recyclerview)

    implementation(libs.androidx.lifecycle.viewmodel)

    implementation(libs.androidx.lifecycle.livedata)

    implementation(libs.androidx.lifecycle.runtime)

    implementation(libs.androidx.navigation.fragment)

    implementation(libs.androidx.navigation.ui)

    implementation(libs.androidx.room.runtime)

    implementation(libs.androidx.room.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)

//    kapt(libs.androidx.room.compiler)

    implementation(libs.kotlinx.coroutines)

    implementation(libs.coil)

    implementation(libs.lottie)

    implementation(libs.androidx.splashscreen)

    implementation(libs.facebook.shimmer)

    implementation(libs.androidx.swiperefreshlayout)

    testImplementation(libs.junit)

    androidTestImplementation(libs.androidx.junit)

    androidTestImplementation(
        libs.androidx.espresso.core
    )
}