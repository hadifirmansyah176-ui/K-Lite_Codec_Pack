plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.klitecodec.playerH"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.klitecodec.playerH"
        minSdk = 21
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        ndk { abiFilters += listOf("armeabi-v7a", "arm64-v8a") }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("org.videolan.android:libvlc-all:3.6.0")
}

// Jaring pengaman: hapus sisa folder package lama (com/example) bila masih ada di repository.
// Folder lama itu membuat build gagal dengan error "Unresolved reference: R".
val deleteOldPackage by tasks.registering(Delete::class) {
    delete(layout.projectDirectory.dir("src/main/java/com/example"))
}
tasks.configureEach {
    if (name == "preBuild") dependsOn(deleteOldPackage)
}
