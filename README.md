<!--
  HolyZalith — project documentation
  Keep compatibility claims evidence-based; update this file when support changes.
-->

<div align="center">

# 🔥 HolyZalith

### Holy GL4ES for Zalith Launcher 2

An unofficial **Renderer Plugin V2** that brings the Holy GL4ES renderer to Zalith Launcher 2 on Android devices across 32-bit ARM, 64-bit ARM, and x86 architectures.

<p>
  <a href="https://github.com/hackfireoffical/HolyZalith/actions/workflows/build.yml">
    <img src="https://github.com/hackfireoffical/HolyZalith/actions/workflows/build.yml/badge.svg?branch=main" alt="Build status">
  </a>
  <img src="https://img.shields.io/badge/Android-ARMv7%20%7C%20ARM64%20%7C%20x86%20%7C%20x86__64-3DDC84?logo=android&logoColor=white" alt="Android ABIs">
  <img src="https://img.shields.io/badge/renderer-GL4ES-6C5CE7" alt="GL4ES renderer">
  <img src="https://img.shields.io/badge/plugin-Renderer%20V2-2563EB" alt="Renderer Plugin V2">
</p>

<p>
  <a href="#-installation">Installation</a> ·
  <a href="#-features">Features</a> ·
  <a href="#-compatibility">Compatibility</a> ·
  <a href="#-building-from-source">Build</a> ·
  <a href="#-troubleshooting">Troubleshooting</a>
</p>

</div>

---

## 📖 Table of contents

- [✨ Overview](#-overview)
- [🚀 Features](#-features)
- [📦 Download](#-download)\n- [🏷️ Releases](#️-releases)
- [📲 Installation](#-installation)
- [⚙️ Technical details](#️-technical-details)
- [📱 Compatibility](#-compatibility)
- [🛠️ Building from source](#️-building-from-source)
- [🧩 Known limitations](#-known-limitations)
- [🧯 Troubleshooting](#-troubleshooting)
- [🤝 Contributing](#-contributing)
- [🙏 Credits and licenses](#-credits-and-licenses)
- [⚖️ Disclaimer](#️-disclaimer)

## ✨ Overview

**HolyZalith** packages the Holy GL4ES native renderer as an installable renderer plugin for Zalith Launcher 2. It adapts the GL4ES build used by MojoLauncher to Zalith Launcher's Renderer Plugin V2 format.

The native library is compiled from source by GitHub Actions. This repository does not bundle a downloaded, prebuilt third-party APK.

> [!IMPORTANT]
> This is an experimental, community-maintained integration. Successful installation does not guarantee that every Minecraft version, mod, shader, or device will work correctly.

## 🚀 Features

| Feature | Details |
| --- | --- |
| 📱 Android support | Targets `armeabi-v7a`, `arm64-v8a`, `x86`, and `x86_64`. |
| 🎮 Launcher integration | Uses Zalith Launcher 2 Renderer Plugin V2. |
| 🧱 GL4ES backend | Packages `libgl4es_114.so`. |
| 🔧 Source-based builds | Compiles the native renderer during the CI workflow. |
| 📦 APK artifact | Publishes a downloadable APK artifact after a successful workflow run. |
| 🔍 Build verification | Checks that the expected native library exists before packaging. |

## 📦 Download

1. Open the [latest successful Build HolyZalith workflow](https://github.com/hackfireoffical/HolyZalith/actions/workflows/build.yml).
2. Select a completed run with a green check mark.
3. Scroll to **Artifacts**.
4. Download **HolyZalith-Renderer-APK**.
5. Extract the downloaded artifact if GitHub provides it as a ZIP archive.

> [!NOTE]
> GitHub Actions artifacts are temporary and currently have a **30-day retention period**. They are build outputs, not permanent releases. A permanent release should only be linked here once one is published.

## 🏷️ Releases\n\nOfficial versioned releases are published on the [GitHub Releases page](https://github.com/hackfireoffical/HolyZalith/releases). Each release includes a universal APK and notes extracted from [CHANGELOG.md](CHANGELOG.md).\n\nReleases are created by pushing a semantic version tag such as `v1.1.0`. The release workflow builds all four native ABIs, signs the APK, verifies its signature and ABI contents, and then publishes it.\n\n### Android signing setup (maintainers)\n\nBefore the first tagged release, add these four repository Actions secrets under **Settings → Secrets and variables → Actions**:\n\n| Secret | Value |\n| --- | --- |\n| `ANDROID_KEYSTORE_BASE64` | Base64-encoded contents of your persistent Java keystore file. |\n| `ANDROID_KEYSTORE_PASSWORD` | Keystore password. |\n| `ANDROID_KEY_ALIAS` | Signing key alias. |\n| `ANDROID_KEY_PASSWORD` | Signing key password. |\n\nGenerate a dedicated release keystore and keep a secure backup. Never commit the keystore or its passwords to the repository. Use the same keystore for every release so users can install updates over previous versions.\n\nTo encode the keystore for the secret, run `base64 -w 0 your-release-key.jks` on Linux. On macOS, use `base64 your-release-key.jks | tr -d \\\"\\n\\"`. Copy the output into `ANDROID_KEYSTORE_BASE64`.\n\nAfter configuring the secrets, push a tag matching `vMAJOR.MINOR.PATCH` (for example `v1.1.0`). Add a matching `## [1.1.0]` section to `CHANGELOG.md` before tagging. The workflow will fail rather than publish an unsigned APK if signing secrets or changelog notes are missing.\n\n## 📲 Installation

1. Download the APK artifact using the steps above.
2. Install the HolyZalith APK on your Android device.
3. Open **Zalith Launcher 2**.
4. Open the launcher's renderer settings.
5. Select **Holy GL4ES (Mojo)** if it appears in the renderer list.
6. Launch a test instance before changing other graphics or mod settings.

> [!WARNING]
> Only install APKs you built yourself or downloaded from a repository/workflow you trust. Android may ask you to approve installation from your file manager or browser.

### If the renderer does not appear

- Confirm that your Zalith Launcher 2 version supports **Renderer Plugin V2**.
- Confirm that the device uses the `arm64-v8a` ABI.
- Check that the APK installation completed successfully.
- Fully close and reopen Zalith Launcher 2, then check the renderer list again.
- If it is still missing, attach the launcher log to a [GitHub issue](https://github.com/hackfireoffical/HolyZalith/issues).

## ⚙️ Technical details

| Component | Value |
| --- | --- |
| Plugin name | Holy GL4ES (Mojo) |
| Plugin package | `com.hackfire.holyzalith` |
| Renderer ID | `opengles2` |
| Plugin format | Zalith Launcher Renderer Plugin V2 |
| Android ABI | `arm64-v8a` |
| Native library | `libgl4es_114.so` |
| Native source | `artdeell/gl4es_extra_extra` |
| Native source branch | `hotfix/float_inputs` |
| Build system | Gradle + Android NDK |
| CI environment | Ubuntu 24.04, Temurin JDK 21 |
| Android NDK | r28c (`28.2.13676358`) |
| Android platform used by native build | API 26 |

### How the build works

```text
GitHub Actions
     │
     ├── Checkout HolyZalith
     ├── Set up Java 21 and Android SDK
     ├── Fetch Holy GL4ES source
     ├── Compile native library for arm64-v8a
     ├── Verify libgl4es_114.so
     ├── Build the Android plugin APK
     └── Upload HolyZalith-Renderer-APK
```

## 📱 Compatibility

### Current target

- **Launcher:** Zalith Launcher 2 with Renderer Plugin V2 support.
- **Operating system:** Android.
- **Architecture:** 64-bit ARM (`arm64-v8a`).
- **Graphics path:** GL4ES / OpenGL ES.

### Important graphics distinction

GL4ES translates desktop OpenGL calls to an OpenGL ES backend. It is not the same thing as a native desktop OpenGL 3.3 Core Profile implementation. A game or mod that explicitly requires OpenGL 3.3 Core Profile may therefore fail even if the device reports support for a newer OpenGL ES version.

Compatibility depends on the Minecraft version, mod loader, mods, shaders, launcher implementation, and device GPU drivers. Test each configuration independently.

## 🛠️ Building from source

You can build the plugin through GitHub Actions without setting up Android Studio locally.

### GitHub Actions

1. Fork this repository or open your own copy.
2. Open the repository's **Actions** tab.
3. Select **Build HolyZalith**.
4. Choose **Run workflow** on the `main` branch.
5. Wait for the build job to finish.
6. Download the **HolyZalith-Renderer-APK** artifact from the completed run.

The workflow also runs automatically for pushes to `main` and pull requests.

### Local build environment

The CI workflow currently uses:

- Ubuntu 24.04
- Eclipse Temurin JDK 21
- Android SDK
- Android NDK r28c
- Android platform 35 and Build Tools 35.0.0
- Gradle 9.4.1

The workflows check out the native source from [artdeell/gl4es_extra_extra](https://github.com/artdeell/gl4es_extra_extra), branch `hotfix/float_inputs`, and compile all four configured Android ABI targets.

## 🧩 Known limitations

- The build workflow requests four ABIs, but actual availability depends on the upstream native source compiling successfully for each target. The CI job verifies all four outputs before uploading an APK.
- GL4ES is a compatibility layer; it does not provide every desktop OpenGL feature.
- Some games, mods, shaders, and rendering paths may be incompatible.
- Performance and stability vary by device and GPU driver.
- Large texture atlases may be rendered incorrectly in some situations. MojoLauncher documents this as a known Holy GL4ES issue; this project does not claim to fix it.
- This project does not guarantee a particular FPS, crash-free operation, or compatibility with any specific modpack.

## 🧯 Troubleshooting

| Problem | What to check |
| --- | --- |
| Renderer is missing | Renderer Plugin V2 support, APK installation, and device ABI. |
| Game fails during startup | Test a clean instance and inspect the complete launcher log. |
| A mod reports an OpenGL requirement | Check whether it requires desktop OpenGL features that GL4ES does not expose. |
| Textures look distorted | Try without high-resolution resource packs and report a reproducible example. |
| Game crashes after renderer initialization | Share the complete log and, if available, the JVM crash report. |
| Performance is unexpectedly low | Compare a clean instance, default settings, and the same scene with another renderer. |

### Reporting a problem

When opening an issue, include:

- Device model and Android version.
- GPU and ABI, if known.
- Zalith Launcher 2 version.
- Minecraft version and mod loader.
- Renderer selected.
- Steps to reproduce the problem.
- A complete launcher log or crash report.

Please remove personal information from logs before posting them publicly.

➡️ [Report a bug](https://github.com/hackfireoffical/HolyZalith/issues/new)

## 🤝 Contributing

Contributions, compatibility reports, and documentation improvements are welcome.

1. Fork the repository.
2. Create a focused branch for your change.
3. Keep changes small and explain why they are needed.
4. Run the available build workflow.
5. Open a pull request with a clear description and test results.

For renderer or native-library changes, include the device/ABI tested and the relevant build output. Avoid reporting untested compatibility as confirmed.

## 🙏 Credits and licenses

HolyZalith depends on and acknowledges the following upstream projects:

| Project | Role |
| --- | --- |
| [artdeell/gl4es_extra_extra](https://github.com/artdeell/gl4es_extra_extra) | Holy GL4ES native renderer source. |
| [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher) | Reference for the Holy GL4ES integration, renderer ID, and native library naming. |
| [ZalithLauncher/RendererPlugin-v2](https://github.com/ZalithLauncher/RendererPlugin-v2) | Renderer Plugin V2 format and DSL reference. |

The upstream GL4ES source is distributed under the **MIT License**. Its license text is included in this repository at [THIRD_PARTY_LICENSES/GL4ES-LICENSE](THIRD_PARTY_LICENSES/GL4ES-LICENSE).

Please consult the individual upstream repositories for their own licensing and attribution terms.

## ⚖️ Disclaimer

HolyZalith is an unofficial community project. It is **not affiliated with, endorsed by, or sponsored by** Zalith Launcher, MojoLauncher, or the maintainers of the upstream GL4ES project.

All product names and trademarks belong to their respective owners.

---

<div align="center">

**Made for the Android Minecraft community.** 🔥

[⬆ Back to top](#-holyzalith)

</div>
