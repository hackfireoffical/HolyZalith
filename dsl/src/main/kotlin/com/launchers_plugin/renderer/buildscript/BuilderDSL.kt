package com.launchers_plugin.renderer.buildscript

import com.launchers_plugin.renderer.buildscript.RendererConfig.Env
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@DslMarker
private annotation class EnvConfigDsl

@EnvConfigDsl
interface EnvConfigScope {
    fun normal(key: String, value: String)
    fun selectable(
        key: String,
        items: RendererConfig.EnvItems,
        check: Boolean? = true,
        title: RendererConfig.MetaString? = null
    )
    fun customizable(
        key: String,
        defaultValue: String? = null,
        title: RendererConfig.MetaString? = null
    )
    fun toggleable(
        key: String,
        value: String,
        toggle: Boolean = true,
        title: RendererConfig.MetaString? = null
    )
}

private class EnvConfigBuilder : EnvConfigScope {
    private val envs = mutableListOf<Env>()

    override fun normal(key: String, value: String) {
        envs.add(Env.NormalEnv(key, value))
    }

    override fun selectable(
        key: String,
        items: RendererConfig.EnvItems,
        check: Boolean?,
        title: RendererConfig.MetaString?
    ) {
        envs.add(Env.SelectableEnv(key, title, check, items))
    }

    override fun customizable(
        key: String,
        defaultValue: String?,
        title: RendererConfig.MetaString?
    ) {
        envs.add(Env.CustomizableEnv(key, title, defaultValue))
    }

    override fun toggleable(
        key: String,
        value: String,
        toggle: Boolean,
        title: RendererConfig.MetaString?
    ) {
        envs.add(Env.ToggleableEnv(key, value, title, toggle))
    }

    fun build(): List<Env> = envs.toList()
}

fun renderer(
    displayName: String,
    rendererId: String,
    rendererGLPath: String,
    rendererEGLPath: String,
    dlopenLibPaths: List<String>,
    env: List<Env>,
    minMCVer: String?,
    maxMCVer: String?,
) = RendererConfig(
    displayName = displayName,
    rendererId = rendererId,
    rendererGLPath = rendererGLPath,
    rendererEGLPath = rendererEGLPath,
    dlopenLibPaths = dlopenLibPaths,
    env = env,
    minMCVer = minMCVer,
    maxMCVer = maxMCVer,
)

fun nativePath(libFileName: String): String = "**|$libFileName"

fun buildEnvs(block: EnvConfigScope.() -> Unit): List<Env> {
    val builder = EnvConfigBuilder()
    return builder.apply(block).build()
}

inline fun <reified T> buildJsonValue(block: () -> T): String {
    val json = Json { ignoreUnknownKeys = true }
    return json.encodeToString(block()).replace("\"", "\\\\"")
}
