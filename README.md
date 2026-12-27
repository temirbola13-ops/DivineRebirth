# Divine Rebirth

Client-side Fabric mod prototype for Minecraft Java 1.21.11.

## Target environment
- Minecraft: 1.21.11
- Fabric Loader: 0.18.4
- Runtime Java: 21
- Build JVM: 25 (required by current Fabric Loom)
- Fabric API: 0.141.1+1.21.11

## Build
Run `gradle build`. The remapped mod JAR is written to `build/libs/`.

## Current prototype
The first implementation adds a cosmic particle burst during the death screen and a reassembly particle effect after respawn. The complete cinematic (player-skin fragments, chained hands, camera work, and restoring the death location/inventory/experience) is still planned work and is not claimed as implemented yet.

CI uses Gradle 9.9.3 and compiles Java 21-compatible bytecode.
