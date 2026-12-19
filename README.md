# Immersive Melodies in Backpacks

Put [Immersive Melodies](https://www.curseforge.com/minecraft/mc-mods/immersive-melodies) instruments in the Jukebox upgrade slot on [Sophisticated Backpacks](https://www.curseforge.com/minecraft/mc-mods/sophisticated-backpacks), [Traveler's Backpack](https://www.curseforge.com/minecraft/mc-mods/travelers-backpack) or [Backpacked](https://www.curseforge.com/minecraft/mc-mods/backpacked). Pick melodies from the same UI as music discs.

Forge 1.20.1, NeoForge 1.21.1, Fabric 1.20.1, Fabric 1.21.1.

## Features

- Instrument in the jukebox slot switches the picker to melodies; the disc/melody toggle hides when an instrument is loaded
- Same paginated list as vanilla discs
- Shuffle and repeat like discs
- Untick a song to leave it out of the playlist and shuffle
- Music plays from the backpack, so nearby players hear it coming from you
- Keeps playing through GUI close, dimension change, and relog

Fabric uses Salandora's [Sophisticated Backpacks port](https://modrinth.com/mod/sophisticated-backpacks-(unoffical-fabric-port)).

## Loaders

| Loader | Minecraft | Mod version |
|---|---|---|
| Forge | 1.20.1 | 1.2.3 |
| NeoForge | 1.21.1 | 1.2.3 |
| Fabric | 1.20.1 | 1.2.3 |
| Fabric | 1.21.1 | 1.2.3 |

## Requires

- Immersive Melodies 0.5.0+ on 1.20.1, 0.6.0+ on 1.21.1
- At least one of: Sophisticated Backpacks 3.24.0+ (Core 1.3.0+; 3.25.0+ and Core 1.4.0+ on NeoForge), or Salandora's Fabric port; Traveler's Backpack 9.1.0+ (10.1.0+ on NeoForge); Backpacked 3.0.0+
- Fabric API on Fabric
- Install on both client and server

## Usage

1. Jukebox upgrade in the backpack.
2. Put an Immersive Melodies instrument in the disc slot.
3. Open the picker, pick a melody, play.

## Building

```
java -classpath "gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain build
```

Branch per loader: `main` (Forge 1.20.1), `1.21.1-neoforge`, `1.20.1-fabric`, `1.21.1-fabric`. OneDrive paths may need `subst X:` so Gradle can spawn.

## License

MIT — see [LICENSE](LICENSE).
