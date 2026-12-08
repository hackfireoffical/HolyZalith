# HolyZalith

**Holy GL4ES renderer plugin for Zalith Launcher 2 (Renderer Plugin V2).**

This project packages the Holy GL4ES build used by [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher) as an installable Zalith Launcher 2 renderer plugin.

## Current target

- Android ABI: `arm64-v8a` (64-bit ARM)
- Renderer ID: `opengles2` (the same ID used by MojoLauncher for GL4ES)
- Native library: `libgl4es_114.so`
- Native source: [artdeell/gl4es_extra_extra](https://github.com/artdeell/gl4es_extra_extra), branch `hotfix/float_inputs`
- Plugin format: Zalith Launcher 2 Renderer Plugin V2

The Android library is compiled from source in GitHub Actions. No prebuilt or third-party APK is bundled in this repository.

## Build

1. Open the **Actions** tab.
2. Select **Build HolyZalith**.
3. Press **Run workflow** (or push a commit).
4. Download the `HolyZalith-Renderer-APK` artifact from the completed run.
5. Install the APK, then select **Holy GL4ES (Mojo)** in Zalith Launcher 2's renderer settings.

The workflow builds the native GL4ES library with Android NDK r28c for arm64-v8a, packages it into the plugin APK, and uploads the APK as an artifact.

## Compatibility notes

- Intended for current Zalith Launcher 2 builds with Renderer Plugin V2 support.
- The initial package targets 64-bit ARM Android devices. Other ABIs are not included yet.
- Holy GL4ES is a GLES2-based desktop OpenGL compatibility renderer. Device driver support and Minecraft/mod compatibility vary.
- MojoLauncher documents a known issue where large texture atlases may appear distorted on Holy GL4ES. This plugin does not claim to fix that issue.

## Credits and licenses

- Holy GL4ES source: [artdeell/gl4es_extra_extra](https://github.com/artdeell/gl4es_extra_extra), MIT License. Its license is included in [THIRD_PARTY_LICENSES/GL4ES-LICENSE](THIRD_PARTY_LICENSES/GL4ES-LICENSE).
- Renderer plugin format and DSL: [ZalithLauncher/RendererPlugin-v2](https://github.com/ZalithLauncher/RendererPlugin-v2).
- MojoLauncher identifies Holy GL4ES as a third-party component and uses `libgl4es_114.so` with renderer ID `opengles2`.

This is an unofficial community plugin and is not affiliated with or endorsed by Zalith Launcher or MojoLauncher.
