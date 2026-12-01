plugins {
    id("com.android.application")
    // AGP 9 内置 Kotlin 编译，只需再挂 Compose 编译器插件
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.auto.superisland"
    compileSdk = 37

    /**
     * 固定签名：keystore 放工程内 build/keystore，不随镜像目录重建而丢失。
     * 每次产出的 APK 签名一致，`pm install -r` 覆盖安装不会报 UPDATE_INCOMPATIBLE。
     */
    signingConfigs {
        create("stable") {
            storeFile = rootProject.file("build/keystore/debug.keystore")
            storePassword = "android"
            keyAlias = "debug"
            keyPassword = "android"
        }
    }

    defaultConfig {
        applicationId = "com.auto.superisland"
        minSdk = 33
        targetSdk = 36
        versionCode = 14
        versionName = "0.8.0"
    }

    // miuix 各模块自带 baseline-prof 与 kotlin 元数据，重复项在这里收敛
    packaging {
        resources {
            excludes += setOf(
                "/META-INF/{AL2.0,LGPL2.1}",
                "/META-INF/*.kotlin_module",
                "DebugProbesKt.bin",
                "kotlin-tooling-metadata.json",
            )
        }
    }

    buildTypes {
        release {
            // Compose + Kotlin + miuix 体积很大，必须开收缩
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            signingConfig = signingConfigs.getByName("stable")
        }
        debug {
            signingConfig = signingConfigs.getByName("stable")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        // AGP 9 内置 Kotlin：开了这个就自动接上 compose 编译器与运行时配置
        compose = true
    }
}

dependencies {
    // 版本锁定：0.9.4 是本机 Gradle 缓存里唯一存在的 miuix 版本，离线构建必须写它。
    // 换版本会直接报 No cached version available for offline mode。
    val miuix = "0.9.4"

    implementation("top.yukonga.miuix.kmp:miuix-ui:$miuix")
    implementation("top.yukonga.miuix.kmp:miuix-preference:$miuix")
    implementation("top.yukonga.miuix.kmp:miuix-icons:$miuix")

    implementation("androidx.activity:activity-compose:1.13.0")

    // 岛协议类型模型（Maven Central 公开包）。
    // 用它替代手搓 JSONObject，直接拿到 SystemUI 支持的全部岛能力面：
    // 大岛/小岛、环形进度、倒计时、等宽数字、多段进度、多按钮、10 种自定义 RemoteViews。
    // 库地址：https://repo1.maven.org/maven2/io/github/d4viddf/hyperisland_kit/0.4.5/
    implementation("io.github.d4viddf:hyperisland_kit:0.4.5")

    // LSPosed 2.x modern API；compileOnly：运行时由框架提供，绝不打包进 APK
    compileOnly("io.github.libxposed:api:102.0.0")
}
