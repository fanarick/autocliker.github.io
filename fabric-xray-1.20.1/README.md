# Fanarick X-Ray — Minecraft Java 1.20.1 / Fabric

This is a **client-side Fabric mod**, not a resource pack. It makes common terrain blocks translucent while leaving ore blocks visible.

## Requirements

- Minecraft Java Edition **1.20.1**
- Fabric Loader for Minecraft 1.20.1
- Fabric API for Minecraft 1.20.1
- Java 17 (required by the mod runtime)

## Get the mod JAR

The repository builds the mod automatically with GitHub Actions:

1. Open the repository's **Actions** tab.
2. Select **Build Fabric X-Ray 1.20.1**.
3. Open the latest successful run.
4. Under **Artifacts**, download **xray-fabric-1.20.1** and extract the JAR.

You can also open the workflow directly:
https://github.com/fanarick/autocliker.github.io/actions/workflows/build-xray.yml

## Install

1. Close Minecraft.
2. Remove the old broken **X-Ray 1.20.1** resource pack from `.minecraft/resourcepacks` (and remove it from the enabled column in the Resource Packs menu).
3. Put the downloaded `xray-fabric-1.20.1-1.0.0.jar` into `.minecraft/mods`.
4. Make sure the Fabric API JAR for Minecraft 1.20.1 is also in `.minecraft/mods`.
5. Launch the **Fabric 1.20.1** profile.

The X-Ray effect is enabled automatically when the client starts. This first version has no toggle key.

## Notes

- This is a client-side visual mod. It does not change the world or mine blocks.
- Some servers prohibit X-Ray; follow the server rules.
- The old folder `xray-1.20.1` is deprecated and must not be enabled as a resource pack.
