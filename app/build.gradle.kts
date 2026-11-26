plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    val nameId = "com.ceyo0134.zalithplugin.turnip710"

    namespace = nameId
    compileSdk = 34

    signingConfigs {
        create("release") {
            keyAlias = "key0"
            keyPassword = "ZALITH_RENDERER_PLUGIN"
            storeFile = file("plugin-key.jks")
            storePassword = "ZALITH_RENDERER_PLUGIN"
        }
    }

    defaultConfig {
        applicationId = nameId
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "4.7"
        ndk { abiFilters += listOf("arm64-v8a") }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
        configureEach {
            //应用名
            //app name
            resValue("string","app_name","Turnip Adreno 710 v4.7")
            //包名后缀
            //package name Suffix
            
            //渲染器在启动器内显示的名称
            //The name displayed by the renderer in the launcher
            manifestPlaceholders["driverName"] = "Turnip Adreno 710 v4.7 (Mesa 27.0.0)"
        }
    }
    packaging {
        jniLibs { useLegacyPackaging = true }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
}