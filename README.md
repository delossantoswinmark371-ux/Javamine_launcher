# JAVAMINE LAUNCHER

**Status: DEVELOPMENT STARTED**

JAVAMINE LAUNCHER is a new Minecraft Java Edition launcher for Android. It is under active development and is not yet a functional Minecraft launcher.

## Development goal

- Full Minecraft Java version management
- Fabric, Forge, and NeoForge support
- Custom mod importing and management
- Modrinth and CurseForge integration
- Custom launcher interface and loading screen
- Microsoft/Minecraft account management
- Android performance optimization
- Long-term Linux-kernel-based foundation

## Repository status

The repository started empty. This foundation establishes the Gradle structure, Android application shell, and a platform-neutral core module for launcher logic.

## Technology direction

- Android: Kotlin and Jetpack Compose
- Core: Platform-neutral Kotlin
- Build: Gradle multi-module project
- Architecture: MVVM-style UI with repositories and use cases
- Storage: AndroidX DataStore initially; SQLite-backed metadata/cache later
- Long-term runtime: Isolated Linux/kernel-oriented execution research

## Running

The Android build is scaffolded but requires an Android SDK and the required SDK packages.

```bash
./gradlew :core:test
./gradlew :app:assembleDebug
```
