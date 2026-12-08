# Android Assistant

## Project status

This repository currently contains Android/Gradle build configuration only. The original files were stored under `.github/workflows/`; they have been moved to their standard Gradle locations without changing their configuration values.

## Current layout

- `app/build.gradle.kts` — Android application module configuration
- `build.gradle.kts` — root Gradle plugin declarations
- `settings.gradle.kts` — Gradle project settings
- `gradle/libs.versions.toml` — dependency and plugin version catalog
- `.github/workflows/build-apk.yml` — GitHub Actions build workflow

## Required before this can produce an installable app

The repository does **not** yet contain:

- `app/src/main/AndroidManifest.xml`
- Android source code under `app/src/main/java/` or `app/src/main/kotlin/`
- Android resources under `app/src/main/res/`
- Gradle Wrapper files (`gradlew`, `gradlew.bat`, and `gradle/wrapper/`)

No application behavior or placeholder screen has been invented. The workflow checks for the missing manifest and stops with an explicit error instead of pretending that an APK was built.

The existing Android configuration targets SDK 34, minimum SDK 26, Java 17, and Android Gradle Plugin 8.2.2.
