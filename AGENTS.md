# Aquatic Torches Renewed

Torches that stay lit underwater. Architectury multi-loader layout (`common`, `fabric`, `neoforge`) for Fabric and NeoForge. This repository is Minecraft **26.4** only.

## Toolchain

| | |
| --- | --- |
| Minecraft | `26.4` |
| Java | 25 (`options.release = 25`) |
| Gradle | `9.9.3` |
| Loom | Architectury `dev.architectury.loom-no-remap` `1.17-SNAPSHOT` |
| Fabric Loader | `0.20.1` |
| Fabric API | `0.169.3+26.4` |
| NeoForge | `26.4.0.21-beta` |

Fabric's [26.4 post](https://fabricmc.net/2026/12/08/264.html) tells single-loader mods to use Loom 1.19 and Gradle 9.8.0. This repo stays on Architectury loom-no-remap, the multi-loader plugin used to build 26.4. Gradle stays on `9.9.3`.

NeoForge 26.4 is still a beta line ([changelog](https://neoforged.net/changelog/)). `neoforge.mods.toml` depends on NeoForge `[26.4-beta,)` so those betas match, and on Minecraft `[26.4,27)`. Fabric uses `~26.4` (`>=26.4.0 <26.5.0`) and `java >= 25`, which is the Java version NeoForge and Fabric both require for 26.x. Mixin `compatibilityLevel` is `JAVA_25`.

Versions live in `gradle.properties`. Published jar versions come from semantic-release (`-Pmod_version`), not from that file.

## Build

```powershell
$env:JAVA_HOME = "D:\Program Files\Eclipse Adoptium\graalvm-jdk-25.0.3+9.1"
.\gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava
```

A port to a new major Minecraft version needs a semantic-release breaking-change footer so the major version bumps:

```text
feat: port to 26.4

BREAKING CHANGE: port to 26.4
```

## Modules

- `common/`: `AquaticTorchBlock`, `AquaticWallTorchBlock`, and `AquaticWater` under `com.euphony.aquatic_torches_renewed`. Both loaders call `AquaticTorchesRenewed.init()`.
- `fabric/`: registers blocks and the standing/wall item through `BuiltInRegistries`, then inserts the item after the redstone torch with `CreativeModeTabEvents`.
- `neoforge/`: `DeferredRegister` on the mod bus from the `@Mod` constructor. The creative-tab listener is `bus.addListener`, because `BuildCreativeModeTabContentsEvent` is a mod-bus event.

## Blocks

Do not copy vanilla `canSurvive`, shapes, `rotate`, or `mirror`. `WallTorchBlock` already has them on 26.4. Wall placement calls `super.getStateForPlacement` and keeps its `null` when no horizontal face is sturdy.

Water state is `AquaticWater`. 26.4 removed `Fluids.FLOWING_WATER`. There is one `Fluids.WATER`, and `FlowingFluid` exposes `getSource()` and `getFlowing(int)`. A waterlogged block schedules water from `updateShape` before `super`, the same hook as `ChainBlock`.

The wall block has no item. Its loot table is the standing torch: `overrideLootTable(standing.getLootTable())`. On 26.4 that method takes the `Optional` `getLootTable()` returns.

Particles are `ParticleTypes.UNDERWATER` and `ParticleTypes.GLOW_SQUID_INK`. Both still exist on 26.4.

## Minecraft source

Look up vanilla with the mcdev MCP tools. Set the active version to `gradle.properties` → `minecraft_version` (`26.4`) with `mc_version`, then use `mc_search`, `mc_get_class`, `mc_get_method`, and `mc_find_refs`.

A cut-off `mc_get_method` body is not missing source. Call `mc_get_class` on that class with `view` `full` and read the method there.

`Identifier` replaced `ResourceLocation`. Use CodeGraph for this repo and fff for file names. Decompiling jars, or searching Gradle and Loom caches for `.java` sources, is not a lookup.

## Links

- CurseForge: https://www.curseforge.com/minecraft/mc-mods/aquatic-torches-renewed
- Modrinth: https://modrinth.com/mod/aquatic-torches-renewed
- Issues: https://github.com/pynickle/Aquatic-Torches-Renewed/issues
