# Dynamic Crafting Output Display

**Author:** offroad_  
**Minecraft:** 1.21.1 (Mounds of Mayhem)  
**Mod Loader:** Fabric (Client-side only)

## What it does

Replaces the vanilla fixed crafting output count with the **total items** you'll receive based on everything currently in the crafting grid.

- Place a full stack of logs → see exactly how many planks you'll get
- Output count updates in real time as you add/remove items
- Tooltip shows a breakdown: `Total: 2 stacks + 32`
- Works in both the **Crafting Table** (3×3) and **Player Inventory** (2×2) grids
- Compatible with vanilla and modded recipes

## Building

### Requirements
- Java JDK 17 or 21 — [Download here](https://adoptium.net/)
- That's it — Gradle downloads everything else automatically

### Steps

1. Download or clone this project folder
2. Open a terminal in the project root
3. Run:

```bash
# On Mac/Linux:
./gradlew build

# On Windows:
gradlew.bat build
```

> First build may take a few minutes to download Minecraft mappings.

4. Find your `.jar` in:
```
build/libs/dynamic-crafting-display-1.0.0.jar
```

5. Drop the `.jar` into your `.minecraft/mods/` folder alongside [Fabric API](https://modrinth.com/mod/fabric-api)

### IDE Setup (Optional)

```bash
./gradlew genSources
```
Then open the project in [IntelliJ IDEA](https://www.jetbrains.com/idea/) Community Edition.

## Dependencies (auto-downloaded)
- Fabric Loader 0.16.7+
- Fabric API 0.102.0+1.21.1

## Notes
- Client-side only — safe to use on any server
- No config needed
- No performance impact
