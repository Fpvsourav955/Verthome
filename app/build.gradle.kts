plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.gms.google.services)
}

android {
    namespace = "com.sourav.verthome"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.sourav.verthome"
        minSdk = 24
        targetSdk = 36
        versionCode = 10
        versionName = "2.0"
        vectorDrawables.useSupportLibrary = true
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        debug {
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {

        implementation (libs.appcompat)
        implementation (libs.firebase.auth)
        implementation (libs.firebase.database)
        implementation (libs.material)
    implementation ("androidx.browser:browser:1.10.0")
    implementation (libs.app.update)

    implementation ("androidx.work:work-runtime:2.11.2")
    implementation("com.google.android.gms:play-services-ads:25.4.0")

    implementation ("androidx.activity:activity-ktx:1.13.0")
        implementation (libs.androidx.constraintlayout.v221)

        implementation (platform(libs.firebase.bom.v33100))

        implementation (libs.gms.play.services.auth)
        implementation (libs.play.services.maps)
        implementation (libs.gms.play.services.location)
        implementation (libs.lottie)
        implementation (libs.circleimageview)

        implementation ("androidx.cardview:cardview:1.0.0")
        implementation (libs.androidx.credentials)
        implementation (libs.retrofit)
        implementation (libs.converter.gson)
    implementation ("com.google.firebase:firebase-messaging-directboot:25.1.1")

        implementation (libs.glide)
        implementation (libs.glide.transformations)
    implementation(libs.activity)
    implementation(libs.firebase.messaging)
    annotationProcessor (libs.compiler)
        testImplementation ("junit:junit:4.13.2")
        androidTestImplementation ("androidx.test.ext:junit:1.3.0")
        androidTestImplementation (libs.espresso.core)
}
    
