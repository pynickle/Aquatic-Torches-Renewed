# Aquatic Torches Renewed

[![CurseForge](https://img.shields.io/badge/CurseForge-f16436?style=for-the-badge&logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/aquatic-torches-renewed)
[![Modrinth](https://img.shields.io/badge/Modrinth-1bd96a?style=for-the-badge&logo=modrinth&logoColor=white)](https://modrinth.com/mod/aquatic-torches-renewed)

**Aquatic Torches Renewed** adds a torch that keeps burning underwater, for **Fabric** and **NeoForge**. It works in singleplayer and on servers. The server needs the mod installed.

## Supported versions

| Minecraft | Java | Loaders | Status |
| --- | --- | --- | --- |
| `26.4` | Java 25 | Fabric, NeoForge | Active |

## Crafting

A glow ink sac above a stick gives four aquatic torches. The item sits in the Functional Blocks creative tab, after the redstone torch. The wall variant is placed against a solid side and drops the same item.

On Fabric, install [Fabric API](https://modrinth.com/mod/fabric-api).

## Development

This branch targets **Minecraft 26.4** on **Java 25**. The layout is Architectury (`common`, `fabric`, `neoforge`), using `loom-no-remap` `1.17-SNAPSHOT` and Gradle `9.9.3`.

```bash
./gradlew :common:compileJava :fabric:compileJava :neoforge:compileJava
```

Loader versions and the game version are in `gradle.properties`. Agent notes for this codebase are in `AGENTS.md`.
