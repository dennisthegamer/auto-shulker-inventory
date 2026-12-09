# Auto Shulker Inventory Loader

A Minecraft mod for **Fabric and NeoForge** that automatically stores items in shulker boxes when your inventory is full.

## Features

- Automatically transfers items to shulker boxes when inventory becomes full
- Works with shift-click operations, including shulker boxes held by the cursor or inside opened containers
- Configurable storage priority system (cursor -> container -> inventory)
- **Configurable target slot**: choose which inventory slot gets emptied — via config, or by hovering a slot in your inventory and pressing the keybind (default **B**); the selected slot is marked with a green outline
- In-game config screen (YetAnotherConfigLib; opened via ModMenu on Fabric or the Mods list on NeoForge)
- Chat/action-bar notifications and sound effects (each can be toggled)
- Supports all shulker box variants (colored + undyed)

## Compatibility

There is a separate download for every Minecraft version – pick the file that matches your game version and mod loader.

| Minecraft | Fabric | NeoForge | Java |
|---|:---:|:---:|:---:|
| 26.4 | ✅ | ✅¹ | 25+ |
| 26.3 | ✅ | ✅ | 25+ |
| 26.2 | ✅ | ✅ | 25+ |
| 26.1 – 26.1.2 | ✅ | 26.1.2 only | 25+ |
| 1.21.9 – 1.21.11 | ✅ | ✅ | 21+ |
| 1.21.6 – 1.21.8 | ✅ | ✅ | 21+ |
| 1.21 – 1.21.5 | ✅ | ✅ | 21+ |

¹ Requires NeoForge 26.4.0.0-beta or newer.

- **Fabric API** – required on Fabric
- **YACL** (YetAnotherConfigLib) – optional, adds the in-game config screen
- **Mod Menu** – optional, Fabric only: opens the config screen from the mod list
- **Server** – install it on the server for multiplayer (storage runs there); players without the mod can still join. In singleplayer just install it in your game

## Download

Download the latest release from [Modrinth](https://modrinth.com/mod/auto-shulker-inventory-loader) or [GitHub Releases](https://github.com/DennisTheGamer/auto-shulker-inventory/releases).

Pick the JAR that matches your Minecraft version **and** your mod loader (`fabric` or `neoforge`):

| Minecraft | Fabric | NeoForge |
|---|---|---|
| 1.21 – 1.21.8 | `auto_shulker_inventory-fabric-1.5.1+mc1.21-1.21.8.jar` | `auto_shulker_inventory-neoforge-1.5.1+mc1.21-1.21.8.jar` |
| 1.21.9 – 1.21.11 | `auto_shulker_inventory-fabric-1.5.1+mc1.21.9-1.21.11.jar` | `auto_shulker_inventory-neoforge-1.5.1+mc1.21.9-1.21.11.jar` |
| 26.1 – 26.1.2 | `auto_shulker_inventory-fabric-1.5.1+mc26.1-26.1.2.jar` | `auto_shulker_inventory-neoforge-1.5.1+mc26.1.2.jar` (26.1.2 only) |
| 26.2 | `auto_shulker_inventory-fabric-1.5.1+mc26.2.jar` | `auto_shulker_inventory-neoforge-1.5.1+mc26.2.jar` |
| 26.3 | `auto_shulker_inventory-fabric-1.5.1+mc26.3.jar` | `auto_shulker_inventory-neoforge-1.5.1+mc26.3.jar` |
| 26.4 | `auto_shulker_inventory-fabric-1.5.2+mc26.4.jar` | `auto_shulker_inventory-neoforge-1.5.2+mc26.4.jar` |

## Installation

### Fabric
1. Install [Fabric Loader](https://fabricmc.net/use/)
2. Download [Fabric API](https://modrinth.com/mod/fabric-api) (optionally [YetAnotherConfigLib](https://modrinth.com/mod/yacl) for the config screen)
3. Download Auto Shulker Inventory Loader (the `-fabric` JAR)
4. Place the JAR files in your `mods` folder
5. Launch Minecraft

### NeoForge
1. Install [NeoForge](https://neoforged.net/)
2. Optionally download [YetAnotherConfigLib](https://modrinth.com/mod/yacl) for the config screen
3. Download Auto Shulker Inventory Loader (the `-neoforge` JAR)
4. Place the JAR files in your `mods` folder
5. Launch Minecraft

## How It Works

When your inventory is full and you pick up items or shift-click items:
1. The mod checks if there are any shulker boxes in your inventory with available space
2. If found, it automatically stores the overflow items in the shulker box
3. Items are stacked efficiently before being stored
4. You'll see a log message indicating items were auto-stored

## Building from Source

```bash
# Clone the repository
git clone https://github.com/DennisTheGamer/auto-shulker-inventory.git
cd auto-shulker-inventory

# Check out the branch for your target Minecraft version, e.g.:
git checkout mc26.4

# Build both loader jars
./gradlew build
```

The compiled JARs will be in `fabric/build/libs/` and `neoforge/build/libs/`.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Credits

- **Author**: Dennis_thegamer
- **Built with**: Fabric, NeoForge, Fabric API
- **Icon**: Custom design

## Support

- Report bugs on [GitHub Issues](https://github.com/DennisTheGamer/auto-shulker-inventory/issues)
- Visit the [Modrinth page](https://modrinth.com/mod/auto-shulker-inventory-loader) for more information
