# Fanarick X-Ray — Minecraft Java 1.20.1 / Fabric

Press **X** to switch X-Ray on and off.

## X-Ray appearance

- Solid terrain/building textures: **5% opacity** in the interior.
- Each texture keeps its original outer **2-pixel border** fully visible.
- Vanilla RGB texture detail is preserved.
- Ores stay fully visible. More stone, brick, Nether, End, prismarine and quartz blocks are included. Water and lava are not modified.
- Fullbright is active only while X-Ray is on, making ores visible in dark caves.
- Turning X-Ray off restores normal Minecraft lighting and opaque block rendering.

The mod generates the altered textures from the official Minecraft 1.20.1 client JAR during the build. No placeholder textures are used.

## Requirements

- Minecraft Java Edition 1.20.1
- Fabric Loader 0.15+
- Fabric API for Minecraft 1.20.1
- Java 17+

## Install

1. Remove older Fanarick X-Ray JAR files from `.minecraft/mods`.
2. Put `xray-fabric-1.20.1-1.5.0.jar` in `.minecraft/mods`.
3. Make sure Fabric API for Minecraft 1.20.1 is also in `.minecraft/mods`.
4. Launch the Fabric 1.20.1 profile.
5. Press **X** to toggle X-Ray and fullbright together.

The key can be changed in **Options → Controls → Key Binds → Fanarick X-Ray**.
