# Changelog

All notable changes to HolyZalith are documented here.

This project follows Semantic Versioning. Release tags use the `vMAJOR.MINOR.PATCH` format.

## [1.1.0] - 2026-12-08

### Added
- Native renderer build targets for `armeabi-v7a`, `arm64-v8a`, `x86`, and `x86_64`.
- Universal APK packaging containing all four Android ABI variants.
- Automated GitHub Releases triggered by version tags.
- Release notes generated from this changelog.
- Release APK signature verification before publishing.
- Configurable Android version name and version code during release builds.

### Changed
- CI now verifies that every expected native library is built and packaged.
- The default app version is now `1.1.0` (version code `10100`).

### Notes
- ABI support is considered confirmed only after the multi-ABI GitHub Actions build succeeds.
- Publishing a signed release requires the Android signing secrets documented in the README.
