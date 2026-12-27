<div align="center">

# BloodMagic AE2 Addition

### Bring **Blood Magic** automation into your **Applied Energistics 2** network.

[![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-green.svg)](https://www.minecraft.net/ru-ru)
[![Forge](https://img.shields.io/badge/Loader-Forge-orange.svg)](https://github.com/NeoForgeMDKs/MDK-Forge-1.20.1-ModDevGradle)
[![License](https://img.shields.io/badge/License-GPLv3-blue.svg)](https://github.com/edgemq/BloodMagicAdditions/blob/1.20.1/LICENSE)
[![CurseForge](https://img.shields.io/badge/Download-CurseForge-red.svg)](https://www.curseforge.com/minecraft/mc-mods/bmaddon)

*Automate Blood Magic crafting using your ME network.*

</div>

---

# About

**BloodMagic AE2 Addition** is a Forge addon that connects **Blood Magic** with **Applied Energistics 2**, allowing you to fully automate Blood Magic crafting while keeping Life Essence, altar tiers, and machine upgrades meaningful.

The mod introduces dedicated AE2-compatible machines capable of crafting Blood Magic recipes directly from your ME network.

---

# Features

- ⚡ Convert **Forge Energy** into **Life Essence**
- 🩸 AE2-compatible **Blood Assembler**
- 🏺 Automate **Blood Altar** recipes
- ⚗️ Automate **Alchemy Table** recipes (without Blood Orb requirements)
- 📜 Custom **Blood Patterns** for AE2 Pattern Encoding Terminal
- 💧 Consume **Life Essence** directly from ME Fluid Storage
- 📦 Automatically return crafted items back into the ME Network
- 🔧 Blood Altar Tier Cards (II–V)
- 🚀 Parallel Processing Card
- ⚡ Blood Speed Card
- 🔋 Full AE2 Speed Card support
- 📖 Optional JEI integration
- 🌍 English & Russian localization
- ⚙️ Modpack-friendly configuration

---

# Machines

## Blood Generator

Converts **Forge Energy (FE)** into **Life Essence**.

Perfect for automatically supplying your ME system with blood without manually filling Soul Networks.

---

## Blood Assembler

An AE2 crafting machine that performs supported Blood Magic recipes automatically.

Supports:

- Blood Altar recipes
- Alchemy Table recipes
- Pattern-based crafting
- Parallel processing
- Machine upgrades

---

# Blood Patterns

Instead of regular AE2 patterns, the addon introduces **Blood Patterns**.

They can be encoded in the **Pattern Encoding Terminal** and used by the Blood Assembler to automate Blood Magic crafting.

---

# Upgrades

The Blood Assembler supports several upgrades:

| Upgrade | Description |
|---------|-------------|
| Blood Speed Card | Faster crafting |
| Parallel Processing Card | Multiple recipes simultaneously |
| AE2 Speed Card | Native AE2 acceleration |
| Tier Cards II–V | Unlock higher Blood Altar recipes |

---

# Life Essence Storage Cells

ME fluid cells that store **only Life Essence**, continuing the AE2 sizes:
**1M, 4M, 16M, 64M, 128M, 256M, 1024M, 2048M** (1M = 1,000,000 bytes, 1 byte = 8 buckets).

Components are crafted from the previous tier (starting from the AE2 256k component) with an Engineering Processor and Blood Magic slates
(Imbued → Demonic → Ethereal). Cell = ME Fluid Cell Housing + component. Supports the Overflow Destruction (void) card.

At equal priority the network fills these cells with Life Essence before any other storage. A storage with a higher priority still goes first.

---

# Recipe Filter (for modpacks)

Control which Blood Magic recipes the Blood Assembler may craft.

**Rule format:** `[kind@]namespace:path`, where `*` matches anything and `kind` is `blood_altar` or `alchemy_table`.
Examples: `bloodmagic:altar/slate`, `bloodmagic:alchemytable/*`, `alchemy_table@*`.

### Config (`config/bmaddon-common.toml`)

```toml
[recipe_filter]
enableBloodAltarRecipes = true
enableAlchemyTableRecipes = true
mode = "blacklist"          # or "whitelist" (empty whitelist = nothing allowed)
recipes = ["bloodmagic:altar/slate"]
showRequirementsInCraftingPlan = true
```

### Datapack: `data/<namespace>/bmaddon_recipe_filters/<name>.json`

```json
{ "replace": false, "deny": ["bloodmagic:altar/*slate"], "allow": [] }
```

Deny always wins. Any `allow` rule turns on whitelist behaviour. Reloads with `/reload`.

### KubeJS (`kubejs/server_scripts/bmaddon.js`)

```js
ServerEvents.highPriorityData(event => {
  event.addJson('kubejs:bmaddon_recipe_filters/pack.json', {
    deny: ['bloodmagic:alchemytable/*', 'blood_altar@bloodmagic:altar/daggerofsacrifice']
  })
})
```

### Why can't it craft?

If an assembler holds a pattern it can't run (altar tier too low, recipe filtered),
the AE2 crafting plan lists a virtual **requirement** under *Missing*, e.g.
"Requires Blood Altar Tier III" or "Recipe disabled by modpack".
Set `showRequirementsInCraftingPlan = false` to hide such patterns instead.

---

# Requirements

### Required

- Minecraft **1.20.1**
- Forge
- Blood Magic
- Applied Energistics 2
- Java 17

### Optional

- JEI (Just Enough Items)

---

# Supported Recipes

✔ Blood Altar

✔ Alchemy Table

More recipe support may be added in future updates.

---

# Download

CurseForge:

https://www.curseforge.com/minecraft/mc-mods/bmaddon

---

# License

This project is licensed under the **GNU GPL v3**.

See the LICENSE file for details.

---

# Credits

Created by **edgemq**

Special thanks to the Blood Magic and Applied Energistics 2 developers for creating the mods this addon integrates with.

Life Essence Storage Cell textures are recolors of Applied Energistics 2 cell textures (generated by `tools/gen_cell_textures.py`).
