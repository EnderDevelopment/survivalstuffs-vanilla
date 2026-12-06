# SurvivalStuffs: Vanilla+ — Performance Mod for Minecraft 1.21.11

SurvivalStuffs: Vanilla+ is a performance-focused Fabric mod for Minecraft 1.21.11 that serves as the companion mod of the Survival Stuffs modpack. It enhances vanilla visuals through a built-in "Vanilla+" resource pack that is enabled automatically on first launch, and it gives players and server admins lightweight performance tooling: a live performance readout with TPS, MSPT, heap memory usage and view distance, plus suggested view/simulation distance presets for tuning servers and clients.

## Install

1. Install the Fabric Loader for Minecraft 1.21.11 (Fabric Loader 0.20.1 or newer).
2. Install Fabric API (required dependency, declared in `fabric.mod.json`).
3. Drop `survivalstuffs-1.0.0.jar` into your `mods` folder.
4. Launch the game. The built-in "Vanilla+" resource pack (`survivalstuffs-vanilla-plus.zip`, provided by the modpack distribution in your `resourcepacks` folder) is enabled automatically on first launch — no need to touch the options screen.

Requirements: Minecraft 1.21.11, Java 21 or newer, Fabric Loader >= 0.20.1, Fabric API.

## Use

- `/perf`
  Shows a one-line live performance readout: TPS, MSPT, heap usage (used/max MB) and current chunk view distance. Values are color-coded (green/yellow/red) for quick reading. Works server-side.
- `/survivalstuffs-tune <low|balanced|high>`
  Prints a suggested performance preset:
  - `low`: view distance 6, simulation distance 5
  - `balanced`: view distance 10, simulation distance 8
  - `high`: view distance 14, simulation distance 12

  These are hints only — apply them yourself in `server.properties` or the video settings screen. The mod never edits `server.properties`.
- `/survivalstuffs`
  Prints mod info (name, version, purpose).
- Welcome message
  Every player receives a short welcome message on join pointing them to `/perf`.

### Notes

- The visual pack is auto-enabled by writing the pack entry into `options.txt`; if the pack zip is missing, the mod logs a warning and the game keeps running normally.
- All commands are available in any environment (singleplayer and dedicated servers).

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/3ba82c2b-d267-49e9-8d4b-b6b39d884e4a?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=3ba82c2b-d267-49e9-8d4b-b6b39d884e4a
