# The Ultimate Universe — Fabric 26.3

A first playable foundation for a large-scale universe exploration mod.

## Target
- Minecraft Java Edition **26.3**
- Fabric Loader **0.20.1**
- Fabric API **0.170.0+26.3**
- Java **25**
- Fabric Loom **1.18.2**
- Gradle **9.7.1**

## Current prototype features
- Fabric mod entrypoint and command registration.
- Deterministic procedural star-system generation from a numeric seed.
- Randomized star classes, binary/trinary systems, and planet/moon/asteroid-belt types.
- Generated body properties: approximate radius, gravity, temperature, atmosphere and rings.
- In-game `/universe` and `/universe scan <seed>` commands.

The generator is intentionally deterministic: scanning the same seed produces the same system. This is the foundation for later persistent discoveries and navigation.

## Build on Windows
1. Install a **JDK 25** and make sure `java -version` reports 25.
2. Install **Gradle 9.7.1** or open this folder in IntelliJ IDEA as a Gradle project.
3. In this folder, run `gradle build`.
4. The mod JAR will be created in `build/libs/`.
5. Install Fabric Loader for Minecraft 26.3 and put the built JAR plus a matching Fabric API JAR in the instance's `mods` folder.

## Test in a development client
Run `gradle runClient` from this project after Gradle has downloaded the dependencies.

## Roadmap
- v0.2: galaxy catalogue, spiral-arm coordinates, star-system map and saved discoveries.
- v0.3: custom space dimension, ship navigation and interplanetary travel.
- v0.4: planet biomes, terrain, weather, gravity and atmosphere gameplay.
- v0.5: black holes, nebulae, neutron stars, rings and cosmic events.
- v0.6: alien civilizations, ruins, missions and technology progression.

## Important scope note
This is the initial source project, not the finished universe. A truly explorable universe needs multiple development milestones, testing and performance work. The first version focuses on a working Fabric foundation and procedural system data rather than pretending every requested feature is already implemented.
