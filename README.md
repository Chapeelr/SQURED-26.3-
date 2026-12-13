# SQURED — Minecraft 26.3 / Fabric

This is a Gradle + Fabric Loom project containing the refreshed Kotlin source files.

## Build

Requirements: JDK 25 and Gradle 9.6.0.

```bash
gradle build
```

The output JAR is written to `build/libs/`.

## Current implemented features

- Right Shift opens the SQURED menu.
- Visual and Player categories with ON/OFF toggles.
- HUD elements: health/dimension, coordinates, FPS, world clock, armor count, sprint state.
- Dark menu panel with category navigation and active-module count.

## Not implemented yet

Combat automation, entity ESP, freecam, inventory automation and other features are not included as working features. The current module list only includes the implemented HUD/QoL items.

## Dependencies

Fabric Loader, Fabric API and Fabric Language Kotlin are runtime dependencies and should be installed separately in the `mods` folder. They are not shaded into this mod JAR.
