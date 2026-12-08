import com.launchers_plugin.renderer.buildscript.buildEnvs
import com.launchers_plugin.renderer.buildscript.buildJsonValue
import com.launchers_plugin.renderer.buildscript.nativePath
import com.launchers_plugin.renderer.buildscript.renderer

plugins {
    id("com.launchers_plugin.renderer.dsl")
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.hackfire.holyzalith"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.hackfire.holyzalith"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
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
        }
        configureEach {
            resValue("string", "app_name", "Holy GL4ES for Zalith")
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
