# CPS X 1.0.0 (Minecraft 1.8.9, Forge)

Client-side CPS monitor. The 1X-5X multiplier only changes a displayed number.
It never creates, repeats or sends clicks.

## Commands
/cps, /cps on, /cps off, /cps 1x to 5x, /cps settings, /cps reset

While installed, /cps is handled on your client, so a server's own /cps is not reached.

## Using it
- CPS counts left clicks in the last second while you are in game, or on the menu's test pad.
- Move the HUD: /cps settings, Move HUD, drag, ESC.
- GUI Scale affects the menus and HUD. Menus shrink if the window is too small.

## Build
Needs JDK 17 (runs Gradle), JDK 8 (compiles the mod), Gradle 7.6.x and internet access.

    gradle build

The mod is build/libs/CPSX-1.0.0.jar (not a "-dev" jar).
Without a local setup: push this folder to a GitHub repository, open Actions,
run "build", and download the CPSX-jar artifact.

## Install
1. Install Forge 1.8.9 (11.15.1.2318) and run it once.
2. Copy the jar into .minecraft/mods.
3. Start the Forge profile and type /cps in a world.

## Settings file
.minecraft/config/cpsx.json. A damaged file is copied to cpsx.json.bak and replaced with defaults.

## Troubleshooting
- "Unsupported class file major version" or plugin errors: run Gradle with JDK 17 and Gradle 7.6, not 8 or 9.
- Toolchain not found: install JDK 8.
- Dependency download fails: check the connection and retry with `gradle build --refresh-dependencies`.
- Mod not listed in game: check you launched Forge 1.8.9 and copied the non-dev jar.
- HUD missing: check CPS Display is ON and F3 is closed.
- CPS stays 0: run /cps on.
- Some servers restrict mods; check their rules.
