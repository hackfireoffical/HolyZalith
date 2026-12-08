import com.launchers_plugin.renderer.buildscript.buildEnvs
import com.launchers_plugin.renderer.buildscript.buildJsonValue
import com.launchers_plugin.renderer.buildscript.nativePath
import com.launchers_plugin.renderer.buildscript.renderer

plugins {
    id("com.launchers_plugin.renderer.dsl")
    alias(libs.plugins.android.application)
}

val releaseKeystoreFile = System.getenv("HOLYZALITH_KEYSTORE_FILE")
val releaseKeystorePassword = System.getenv("HOLYZALITH_KEYSTORE_PASSWORD")
val releaseKeyAlias = System.getenv("HOLYZALITH_KEY_ALIAS")
val releaseKeyPassword = System.getenv("HOLYZALITH_KEY_PASSWORD")

android {
    namespace = "com.hackfire.holyzalith"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.hackfire.holyzalith"
        minSdk = 26
        targetSdk = 35
        versionCode = providers.gradleProperty("versionCode").orNull?.toInt() ?: 10100
        versionName = providers.gradleProperty("versionName").orNull ?: "1.1.0"

        ndk {
            abiFilters += listOf("armeabi-v7a", "arm64-v8a", "x86", "x86_64")
        }
    }

    signingConfigs {
        create("release") {
            if (!releaseKeystoreFile.isNullOrBlank()) {
                storeFile = file(releaseKeystoreFile)
            }
            storePassword = releaseKeystorePassword
            keyAlias = releaseKeyAlias
            keyPassword = releaseKeyPassword
        }
    }

    buildFeatures {
        resValues = true
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("release")
        }
        configureEach {
            resValue(
                "string",
                "config",
                buildJsonValue {
                    renderer(
                        displayName = "Holy GL4ES (Mojo)",
                        rendererId = "opengles2",
                        rendererGLPath = "libgl4es_114.so",
                        rendererEGLPath = nativePath("libgl4es_114.so"),
                        dlopenLibPaths = emptyList(),
                        env = buildEnvs {
                            normal("LIBGL_NOERROR", "1")
                            normal("force_glsl_extensions_warn", "true")
                            normal("allow_higher_compat_version", "true")
                            normal("allow_glsl_extension_directive_midshader", "true")
                        },
                        minMCVer = null,
                        maxMCVer = null
                    )
                }
            )
        }
    }
}
