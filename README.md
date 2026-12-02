# Combat Trainer — Fabric 1.21.11

A client-only **synthetic event simulator** for anti-cheat validation. This project intentionally does not automate combat, inspect player hitboxes, change hotbar slots, send attack packets, or interact with other players.

## Included

- Fabric client mod for Minecraft 1.21.11.
- `RIGHT SHIFT` opens the in-game GUI.
- Lunge Macro test toggle and synthetic scenario.
- Auto Mace test toggle and synthetic scenario.
- JSON Lines event log with wall-clock timestamps and synthetic relative offsets.
- Persistent module toggles in a properties config.

## Requirements

- Java 21
- Gradle 9.2.1 or a compatible Gradle installation
- Fabric Loader 0.18.1
- Fabric API 0.141.1+1.21.11

## Build

From this project directory:

```bash
gradle build
```

The remapped mod JAR will be created under:

```text
build/libs/combattrainer-1.0.0.jar
```

If your Gradle installation is older or incompatible, use Gradle 9.2.1.

## Install

1. Install Fabric Loader for Minecraft 1.21.11.
2. Install the matching Fabric API.
3. Copy `build/libs/combattrainer-1.0.0.jar` into `%appdata%\.minecraft\mods`.
4. Launch the Fabric 1.21.11 profile.
5. Press `RIGHT SHIFT` in-game.

## Output files

- Config: `.minecraft/config/combat-trainer.properties`
- Event log: `.minecraft/config/combat-trainer/events.jsonl`

Each JSONL line is a standalone event. `simulatedOffsetMs` is a scenario-relative marker, not a measured real network or client timing value.

## Project notes

The scenarios are deliberately synthetic. They create test records for downstream analysis but do not produce real client inputs or serverbound packets. To test a server detector end-to-end, add a separate test harness on a private server that consumes these scenario definitions and generates controlled, explicitly labeled test fixtures.
