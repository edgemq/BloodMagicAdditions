# BMAddon

AE2 automation addon for Blood Magic on Minecraft 1.20.1 and NeoVitae on Minecraft/NeoForge 26.1.2.

[![Minecraft](https://img.shields.io/badge/Minecraft-26.1.2-green.svg)](https://www.minecraft.net/)
[![Loader](https://img.shields.io/badge/Loader-NeoForge-orange.svg)](https://neoforged.net/)
[![License](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)

## About

BMAddon connects Blood Magic-style crafting with Applied Energistics 2. The project page covers two release lines:

- Blood Magic builds for Minecraft 1.20.1.
- NeoVitae builds for Minecraft/NeoForge 26.1.2.

This branch targets the NeoVitae 26.1.2 line. It adds AE2-compatible automation for Ara Vitae and Tabula Vitae recipes, while using Essentia Vitae as the required fluid resource.

## Features

- Converts Forge Energy into Essentia Vitae.
- Adds an AE2-compatible Ara Vitae Assembler.
- Automates Ara Vitae recipes.
- Automates Tabula Vitae recipes.
- Adds custom encoded patterns for AE2 Pattern Encoding Terminal.
- Consumes Essentia Vitae from ME fluid storage.
- Returns crafted outputs to the ME network.
- Supports Ara Vitae tier cards II-V.
- Supports parallel processing and speed upgrades.
- Includes optional JEI integration.
- Includes English and Russian localization.
- Provides modpack-friendly common config values.

## BMAddon26.1.2-beta

This beta targets Minecraft 26.1.2, NeoForge 26.1.2, NeoVitae, and AE2 26.x.

Changes in this build:

- Updated item tooltips and client rendering calls for Minecraft/NeoVitae 26.1.2.
- Fixed Blood Generator GUI sync so stored energy and Essentia Vitae values update on the client.
- Fixed Ara Vitae Assembler pattern inventory updates so newly inserted encoded patterns are immediately visible to ME crafting.
- Adjusted Ara Vitae Assembler GUI positioning for the machine panel and player inventory.
- Reduced encoded Blood Pattern tooltip noise so encoded patterns are easier to read.

## Machines

### Blood Generator

Converts Forge Energy into Essentia Vitae and stores it as a fluid resource for automation.

### Ara Vitae Assembler

An AE2 crafting machine that runs supported NeoVitae recipes from encoded patterns.

Supported recipe families:

- Ara Vitae
- Tabula Vitae

## Patterns

The addon provides a custom pattern item for AE2. Encode it in the AE2 Pattern Encoding Terminal to store an Ara Vitae or Tabula Vitae recipe, then place the pattern in the assembler.

## Upgrades

| Upgrade | Description |
| --- | --- |
| Blood Speed Card | Faster crafting |
| Parallel Processing Card | Multiple active crafts |
| AE2 Speed Card | Native AE2 acceleration |
| Tier Cards II-V | Unlock higher Ara Vitae recipe tiers |

## Essentia Vitae Storage Cells

ME fluid cells that store **only Essentia Vitae**, continuing the AE2 sizes:
**1M, 4M, 16M, 64M, 128M, 256M, 1024M, 2048M** (1M = 1,000,000 bytes, 1 byte = 8 buckets).

Components are crafted from the previous tier (starting from the AE2 256k component) with an Engineering Processor and NeoVitae slates
(Tabula Animata → Tabula Spiritus → Tabula Aetherea). Cell = ME Fluid Cell Housing + component. Supports the Overflow Destruction (void) card.

At equal priority the network fills these cells with Essentia Vitae before any other storage. A storage with a higher priority still goes first.

---

## JEI Recipe Transfer

AE2 has no JEI integration on this version, so BMAddon adds its own **+** button for Ara Vitae and Tabula Vitae recipes
in the Pattern Encoding Terminal. Put a blank Blood Pattern into the terminal, press **+** in JEI, then **Encode**.

---

## Recipe Filter (for modpacks)

Control which NeoVitae recipes the Ara Vitae Assembler may craft.

**Rule format:** `[kind@]namespace:path`, where `*` matches anything and `kind` is `blood_altar` (Ara Vitae) or `alchemy_table` (Tabula Vitae).
Examples: `neovitae:ara_vitae/blood_lantern`, `neovitae:alchemytable/*`, `alchemy_table@*`.

### Config (`config/bmaddon-common.toml`)

```toml
[recipe_filter]
enableBloodAltarRecipes = true
enableAlchemyTableRecipes = true
mode = "blacklist"          # or "whitelist" (empty whitelist = nothing allowed)
recipes = ["neovitae:ara_vitae/blood_lantern"]
showRequirementsInCraftingPlan = true
```

### Datapack: `data/<namespace>/bmaddon_recipe_filters/<name>.json`

```json
{ "replace": false, "deny": ["neovitae:ara_vitae/*_tool"], "allow": [] }
```

Deny always wins. Any `allow` rule turns on whitelist behaviour. Reloads with `/reload`.

### KubeJS (`kubejs/server_scripts/bmaddon.js`)

```js
ServerEvents.highPriorityData(event => {
  event.addJson('kubejs:bmaddon_recipe_filters/pack.json', {
    deny: ['neovitae:alchemytable/*', 'blood_altar@neovitae:ara_vitae/blood_lantern']
  })
})
```

### Why can't it craft?

If an assembler holds a pattern it can't run (altar tier too low, recipe filtered),
the AE2 crafting plan shows the reason in place of "Partial plan", e.g.
"⚠ Blood Lantern: needs Ara Vitae Tier III" or "recipe disabled by modpack".
Set `showRequirementsInCraftingPlan = false` to hide such patterns instead.

---

## Requirements

### NeoVitae 26.1.2 beta

- Minecraft 26.1.2
- NeoForge 26.1.2
- NeoVitae
- Applied Energistics 2
- Java 25

### Blood Magic 1.20.1 builds

- Minecraft 1.20.1
- Forge
- Blood Magic
- Applied Energistics 2

Optional:

- JEI

## Development

Build and compile with Gradle:

```powershell
.\gradlew.bat compileJava --no-configuration-cache
```

NeoVitae is resolved through CurseMaven in this port.

## License

This project is licensed under the GNU GPL v3. See [LICENSE](LICENSE) for details.
