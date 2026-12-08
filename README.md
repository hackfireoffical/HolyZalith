<!-- HolyZalith project documentation -->

<div align="center">

# 🔥 HolyZalith

### Holy GL4ES for Zalith Launcher 2

An unofficial **Renderer Plugin V2** bringing Holy GL4ES to Zalith Launcher 2 across four Android CPU architectures.

<p>
  <a href="https://github.com/hackfireoffical/HolyZalith/actions/workflows/build.yml"><img src="https://github.com/hackfireoffical/HolyZalith/actions/workflows/build.yml/badge.svg?branch=main" alt="Build status"></a>
  <img src="https://img.shields.io/badge/Android-ARMv7%20%7C%20ARM64%20%7C%20x86%20%7C%20x86__64-3DDC84?logo=android&logoColor=white" alt="Android ABIs">
  <img src="https://img.shields.io/badge/renderer-GL4ES-6C5CE7" alt="GL4ES renderer">
  <img src="https://img.shields.io/badge/plugin-Renderer%20V2-2563EB" alt="Renderer Plugin V2">
</p>

<p>
  <a href="#-download">Download</a> ·
  <a href="#-installation">Installation</a> ·
  <a href="#-compatibility">Compatibility</a> ·
  <a href="#-building-from-source">Build</a> ·
  <a href="#-troubleshooting">Troubleshooting</a>
</p>

</div>

---

## 📖 Table of contents

- [✨ Overview](#-overview)
- [🚀 Features](#-features)
- [📦 Download](#-download)
- [🏷️ Releases and versioning](#️-releases-and-versioning)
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

The native renderer is compiled from source by GitHub Actions. The project builds a single universal APK containing the native library for each configured Android ABI.

> [!IMPORTANT]
> This is an experimental community integration. Building for an ABI does not guarantee that every device, GPU driver, Minecraft version, mod, or shader will work correctly.

## 🚀 Features

| Feature | Details |
| --- | --- |
| 📱 Four Android ABIs | `armeabi-v7a`, `arm64-v8a`, `x86`, and `x86_64`. |
| 🎮 Launcher integration | Zalith Launcher 2 Renderer Plugin V2. |
| 🧱 GL4ES backend | Packages `libgl4es_114.so`. |
| 🔧 Source-based builds | Native renderer compiled by Android NDK in CI. |
| 📦 Universal APK | One APK containing all four ABI variants. |
| 🏷️ Automated releases | Version tags trigger signed GitHub Releases with changelog notes. |
| 🔍 Build verification | CI checks each native library and confirms all four are packaged. |

## 📦 Download

### Latest stable release

Download the latest published APK from:

**[➡️ HolyZalith Releases](https://github.com/hackfireoffical/HolyZalith/releases/latest)**

Each stable release provides a universal APK named similar to `HolyZalith-v1.1.0-universal.apk`.

### Development builds

1. Open [GitHub Actions](https://github.com/hackfireoffical/HolyZalith/actions/workflows/build.yml).
2. Select a completed **Build HolyZalith** run with a green check mark.
3. Scroll to **Artifacts**.
4. Download **HolyZalith-Universal-Renderer-APK**.
5. Extract the artifact ZIP to access the APK.

> [!NOTE]
> Development artifacts expire after 30 days. Use a published GitHub Release for stable downloads.

## 🏷️ Releases and versioning

Releases use Semantic Versioning: `MAJOR.MINOR.PATCH`.

- **MAJOR** — incompatible changes.
- **MINOR** — new features or architecture support.
- **PATCH** — fixes and smaller improvements.

The release workflow runs when a version tag such as `v1.1.0` is pushed. It:

1. Checks the tag and calculates the Android version code.
2. Extracts the matching section from `CHANGELOG.md`.
3. Builds the native libraries for all four ABIs.
4. Builds and signs the release APK.
5. Verifies the APK signature and confirms all four ABI libraries are present.
6. Publishes a GitHub Release with the APK and changelog notes.

### 🔐 One-time signing setup (maintainers)

A persistent signing key is required so users can install future releases as updates without uninstalling the previous version.

Create a dedicated Android release keystore and securely back it up. Then add these repository secrets under **Settings → Secrets and variables → Actions**:

| GitHub Actions secret | Contents |
| --- | --- |
| `ANDROID_KEYSTORE_BASE64` | Base64-encoded keystore file. |
| `ANDROID_KEYSTORE_PASSWORD` | Keystore password. |
| `ANDROID_KEY_ALIAS` | Signing key alias. |
| `ANDROID_KEY_PASSWORD` | Signing key password. |

On Linux, encode the keystore with:

```bash
base64 -w 0 your-release-key.jks
```

On macOS:

```bash
base64 your-release-key.jks | tr -d '\n'
```

Copy the output into `ANDROID_KEYSTORE_BASE64`. Never commit the keystore or passwords to the repository. Keep the same keystore for every release.

Before tagging a release, add a matching heading and notes to `CHANGELOG.md`, for example `## [1.1.0] - 2026-12-08`. Then push the tag `v1.1.0`. The workflow intentionally stops if the signing secrets or matching changelog entry are missing.

## 📲 Installation

1. Download the APK from the [Releases page](https://github.com/hackfireoffical/HolyZalith/releases/latest).
2. Install the APK on your Android device.
3. Open **Zalith Launcher 2**.
4. Open the launcher's renderer settings.
5. Select **Holy GL4ES (Mojo)** if it appears in the renderer list.
6. Launch a test instance before changing other graphics or mod settings.

> [!WARNING]
> Only install APKs you built yourself or downloaded from a repository/workflow you trust. Android may ask you to approve installation from your file manager or browser.

### If the renderer does not appear

- Confirm that your Zalith Launcher 2 version supports **Renderer Plugin V2**.
- Confirm that your device ABI is included in the APK.
- Check that APK installation completed successfully.
- Fully close and reopen Zalith Launcher 2, then check the renderer list again.
- If it is still missing, attach the launcher log to a [GitHub issue](https://github.com/hackfireoffical/HolyZalith/issues).

## ⚙️ Technical details

| Component | Value |
| --- | --- |
| Plugin name | Holy GL4ES (Mojo) |
| Plugin package | `com.hackfire.holyzalith` |
| Renderer ID | `opengles2` |
| Plugin format | Zalith Launcher Renderer Plugin V2 |
| Android ABIs | `armeabi-v7a`, `arm64-v8a`, `x86`, `x86_64` |
| Native library | `libgl4es_114.so` |
| Native source | [artdeell/gl4es_extra_extra](https://github.com/artdeell/gl4es_extra_extra), branch `hotfix/float_inputs` |
| Build system | Gradle + Android NDK |
| CI environment | Ubuntu 24.04, Temurin JDK 21 |
| Android NDK | r28c (`28.2.13676358`) |
| Android platform used by native build | API 26 |
| Current project version | 1.1.0 (version code 10100) |

### Build pipeline

```text
GitHub Actions
     │
     ├── Checkout HolyZalith and GL4ES source
     ├── Set up Java 21 and Android SDK
     ├── Compile armeabi-v7a / arm64-v8a / x86 / x86_64
     ├── Verify all four native libraries
     ├── Package the universal renderer APK
     └── Upload the APK artifact
```

## 📱 Compatibility

### Supported build targets

| ABI | Architecture | Typical devices |
| --- | --- | --- |
| `armeabi-v7a` | 32-bit ARM | Older 32-bit Android devices |
| `arm64-v8a` | 64-bit ARM | Most modern Android phones and tablets |
| `x86` | 32-bit Intel/AMD | Older x86 Android devices and some emulators |
| `x86_64` | 64-bit Intel/AMD | 64-bit x86 Android devices and emulators |

Android only loads the native library matching the device's supported ABI. The universal APK contains all four variants; it does not make an unsupported CPU architecture compatible with a device.

### Important graphics distinction

GL4ES translates desktop OpenGL calls to an OpenGL ES backend. It is not the same thing as a native desktop OpenGL 3.3 Core Profile implementation. A game or mod that explicitly requires OpenGL 3.3 Core Profile may therefore fail even if the device reports support for a newer OpenGL ES version.

Compatibility depends on the Minecraft version, mod loader, mods, shaders, launcher implementation, and device GPU drivers. Test each configuration independently.

## 🛠️ Building from source

You can build the plugin through GitHub Actions without installing Android Studio locally.

### GitHub Actions

1. Open the repository's **Actions** tab.
2. Select **Build HolyZalith**.
3. Choose **Run workflow** on the `main` branch, or push a commit to `main`.
4. Wait for the build job to finish.
5. Download **HolyZalith-Universal-Renderer-APK** from the completed run.

The workflow also runs for pull requests.

### Local build environment

The CI and release workflows currently use:

- Ubuntu 24.04
- Eclipse Temurin JDK 21
- Android SDK
- Android NDK r28c
- Android platform 35 and Build Tools 35.0.0
- Gradle 9.4.1

The native source is checked out from [artdeell/gl4es_extra_extra](https://github.com/artdeell/gl4es_extra_extra), branch `hotfix/float_inputs`.

## 🧩 Known limitations

- The workflows request four ABIs, and CI verifies that each native library is built and packaged. Actual device compatibility still depends on the upstream code, Android version, and GPU driver.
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

| Project | Role |
| --- | --- |
| [artdeell/gl4es_extra_extra](https://github.com/artdeell/gl4es_extra_extra) | Holy GL4ES native renderer source. |
| [MojoLauncher](https://github.com/MojoLauncher/MojoLauncher) | Reference for the Holy GL4ES integration, renderer ID, and native library naming. |
| [ZalithLauncher/RendererPlugin-v2](https://github.com/ZalithLauncher/RendererPlugin-v2) | Renderer Plugin V2 format and DSL reference. |

The upstream GL4ES source is distributed under the **MIT License**. Its license text is included at [THIRD_PARTY_LICENSES/GL4ES-LICENSE](THIRD_PARTY_LICENSES/GL4ES-LICENSE).

Please consult the individual upstream repositories for their own licensing and attribution terms.

## ⚖️ Disclaimer

HolyZalith is an unofficial community project. It is **not affiliated with, endorsed by, or sponsored by** Zalith Launcher, MojoLauncher, or the maintainers of the upstream GL4ES project.

All product names and trademarks belong to their respective owners.

---

<div align="center">

**Made for the Android Minecraft community.** 🔥

[⬆ Back to top](#-holyzalith)

</div>
