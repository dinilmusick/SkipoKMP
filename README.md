# SkipoKMP

Application Builder & Composition Engine (`Skipo`) for **Kotlin Multiplatform** (Android / JVM & iOS) in the **ULTRST Armada** ecosystem.

## Targets
- `jvm()` (Android / JVM compatible)
- `iosArm64()`, `iosSimulatorArm64()`, `iosX64()`

## Responsibilities
- Composes `KloksKMP` services and `FloksKMP` UI planes (`AUTH`, `WORKSPACES`, `MAIN`, `SETTINGS`)
- Capability resolution & `.skipo` manifest contracts
- Composition drift verification (`SkipoComposer.verifyDrift()`)

## Build & Test
```bash
gradle jvmTest --no-daemon
```
