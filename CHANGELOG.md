# Change Log

## [Unreleased]
[Unreleased]: https://github.com/solcott/kmp-parcelize/compare/1.1.0...HEAD

Changed:
- Kotlin 2.5.0 and Compose Multiplatform 1.13.0.

Removed:
- `watchosArm32` target. Kotlin 2.5.0 no longer supports compiling for it.
- `androidNativeArm32`, `androidNativeArm64`, `androidNativeX64` and `androidNativeX86` targets,
  which Kotlin 2.5.0 deprecates for removal.

## [1.1.0] - 2026-11-23
[1.1.0]: https://github.com/solcott/kmp-parcelize/releases/tag/1.1.0

Added:
- Common `Parcel`, `Parceler`, `@TypeParceler` and `@WriteWith` for custom parcelers ([#64](https://github.com/solcott/kmp-parcelize/issues/64))

Changed:
- Snapshot builds of the next version are now published from `main` to the Maven Central
  snapshots repository.

## [1.0.0] - 2026-04-14
[1.0.0]: https://github.com/solcott/kmp-parcelize/releases/tag/1.0.0

Changed:
- Initial release

