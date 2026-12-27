<div align="center">

<img src="docs/images/banner.png" alt="BloodMagic AE2 Addition">

[![Minecraft](https://img.shields.io/badge/Minecraft-1.20.1-4c9a2a?style=for-the-badge)](https://www.minecraft.net/)
[![Loader](https://img.shields.io/badge/Loader-Forge-e07b39?style=for-the-badge)](https://files.minecraftforge.net/)
[![License](https://img.shields.io/badge/License-GPLv3-3b6ea5?style=for-the-badge)](LICENSE)
[![Download](https://img.shields.io/badge/Download-CurseForge-b3202c?style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/bmaddon)

**Automate Blood Magic crafting with Applied Energistics 2.**

[Quick start](#quick-start) • [Machines](#machines) • [Storage cells](#storage-cells) • [Recipes](#recipes) • [Configuration](#configuration) • [For modpacks](#for-modpacks)

Other versions: **1.20.1** • [1.21.1](https://github.com/edgemq/BloodMagicAdditions/tree/1.21.1-independent) • [26.1.2](https://github.com/edgemq/BloodMagicAdditions/tree/NeoVitae26.1.2)

</div>

---

Order Blood Altar and Alchemy Table items straight from your ME terminal. The addon makes Life Essence from energy, stores it in your network and crafts with it, while altar tiers still matter.

```mermaid
flowchart LR
    FE([Forge Energy]) --> G[Blood Generator]
    G -->|Life Essence| ME[(ME network)]
    ME -->|items + Life Essence| A[Blood Assembler]
    A -->|results| ME
```

## Highlights

- **No physical altar needed.** The Blood Assembler runs Blood Altar and Alchemy Table recipes by itself, and Alchemy Table recipes need no Blood Orb.
- **Blood from energy.** The Blood Generator turns Forge Energy into Life Essence.
- **Huge dedicated cells.** From 1M to 2048M, and they fill before other storage.
- **Clear answers.** If something can't be crafted, the AE2 crafting plan tells you why.
- **Modpack friendly.** Block or allow recipes through the config, datapacks or KubeJS.
- **In-game guide** in the Blood Magic book. Available in English and Russian.

## Quick start

1. Place a **Blood Generator** and give it Forge Energy.
2. Move the Life Essence into your network with an ME Import Bus, or put an ME Interface next to the generator.
3. Store it in an **Life Essence Storage Cell** or any AE2 fluid cell.
4. Put a blank **Blood Pattern** into a Pattern Encoding Terminal in **Processing** mode, lay out the recipe and press **Encode**.
5. Connect a **Blood Assembler** to the network, then insert the pattern and the Tier Card your recipe needs.
6. Order the item from your ME terminal.

> [!TIP]
> The generator pushes Life Essence into any adjacent block that accepts fluids. If you use an Import Bus, keep tanks and altars away from it or set `autoOutput = false`.

## Machines

### Blood Generator

Turns Forge Energy into Life Essence: by default **10 mB per tick for 1,000 FE** (200 mB per second). It doesn't take upgrade cards, but its speed can be changed in the [config](#configuration).

### Blood Assembler

Works as its own AE2 pattern provider and holds up to **9 patterns** and **9 upgrade cards**. Items and Life Essence come from the network, and the results go back into it.

| | Card | Effect |
|:-:|---|---|
| <img src="docs/images/tier_2.png" width="24" alt=""> <img src="docs/images/tier_3.png" width="24" alt=""> <img src="docs/images/tier_4.png" width="24" alt=""> <img src="docs/images/tier_5.png" width="24" alt=""> | Tier Cards II–V | Raise the altar tier. Without a card it is tier I, and only the highest card counts |
| <img src="docs/images/speed.png" width="24" alt=""> | Blood Speed Card | Faster crafts, equal to 4 AE2 Acceleration Cards |
| | AE2 Acceleration Card | Faster crafts, up to 4 cards |
| <img src="docs/images/parallel.png" width="24" alt=""> | Parallel Processing Card | 2 crafts at once per card, up to 8 with four cards (1 without any) |

### <img src="docs/images/pattern.png" width="28" alt=""> Blood Patterns

Blood Patterns replace AE2 processing patterns for Blood Altar and Alchemy Table recipes. **Shift + right click** clears an encoded pattern.

### Why can't it craft?

If an assembler holds a pattern it can't run, the AE2 crafting plan shows the reason, for example `Requires Blood Altar Tier III`.

## Storage cells

ME cells that hold **only Life Essence**:

| 1M | 4M | 16M | 64M | 128M | 256M | 1024M | 2048M |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|
| <img src="docs/images/cell_1m.png" width="40" alt=""> | <img src="docs/images/cell_4m.png" width="40" alt=""> | <img src="docs/images/cell_16m.png" width="40" alt=""> | <img src="docs/images/cell_64m.png" width="40" alt=""> | <img src="docs/images/cell_128m.png" width="40" alt=""> | <img src="docs/images/cell_256m.png" width="40" alt=""> | <img src="docs/images/cell_1024m.png" width="40" alt=""> | <img src="docs/images/cell_2048m.png" width="40" alt=""> |

- 1M is 1,000,000 bytes, and one byte holds 8 buckets.
- At equal priority they fill **before any other storage**. A storage with a higher priority still goes first.
- They accept the Overflow Destruction Card, which deletes Life Essence once the cell is full.

## Recipes

<details>
<summary><b>Machines and patterns</b></summary>

| Item | How to make it |
|---|---|
| Blood Generator | Hellfire Forge: AE2 Energy Acceptor + Imbued Slate + Lava Crystal + Rune of Sacrifice (200 Demon Will needed, 60 used) |
| Blood Assembler | Blood Altar tier V: AE2 Molecular Assembler + 20,000 mB |
| Blood Pattern | Crafting table: AE2 Blank Pattern surrounded by 4 × Weak Blood Shard |

</details>

<details>
<summary><b>Upgrade cards</b> (made in the Blood Altar)</summary>

| | Card | Input | Altar tier | Life Essence, mB |
|:-:|---|---|:-:|--:|
| <img src="docs/images/tier_2.png" width="24" alt=""> | Tier Card II | Rune of Capacity | II | 2,000 |
| <img src="docs/images/tier_3.png" width="24" alt=""> | Tier Card III | Tier Card II | III | 5,000 |
| <img src="docs/images/tier_4.png" width="24" alt=""> | Tier Card IV | Tier Card III | IV | 10,000 |
| <img src="docs/images/tier_5.png" width="24" alt=""> | Tier Card V | Tier Card IV | V | 20,000 |
| <img src="docs/images/parallel.png" width="24" alt=""> | Parallel Processing Card | AE2 Capacity Card | III | 5,000 |
| <img src="docs/images/speed.png" width="24" alt=""> | Blood Speed Card | AE2 Acceleration Card | IV | 10,000 |

</details>

<details>
<summary><b>Storage cells</b></summary>

A cell is an **ME Fluid Cell Housing + component**. Each component is built around an Engineering Processor from components of the previous size.

| Component | Previous component | Slates |
|---|---|---|
| 1M | 4 × AE2 256k ME Storage Component | 4 × Imbued Slate |
| 4M | 4 × 1M | 4 × Imbued Slate |
| 16M | 4 × 4M | 4 × Demonic Slate |
| 64M | 4 × 16M | 4 × Demonic Slate |
| 128M | 2 × 64M | 6 × Ethereal Slate |
| 256M | 2 × 128M | 6 × Ethereal Slate |
| 1024M | 4 × 256M | 4 × Ethereal Slate |
| 2048M | 2 × 1024M | 6 × Ethereal Slate |

</details>

## Configuration

Everything is in `config/bmaddon-common.toml`. The most useful options:

| Section | Option | Default | What it does |
|---|---|--:|---|
| `blood_generator` | `lifeEssencePerOperation` | 10 | Life Essence made per operation, in mB |
| `blood_generator` | `energyPerOperation` | 1000 | FE used per operation |
| `blood_generator` | `workIntervalTicks` | 1 | Ticks between operations |
| `blood_generator` | `autoOutput` | true | Push Life Essence into adjacent blocks |
| `blood_altar_assembler` | `baseCraftTimeTicks` | 200 | Craft time without cards |
| `blood_altar_assembler` | `lifeEssenceMultiplier` | 1.0 | Life Essence cost multiplier |
| `blood_altar_assembler` | `maxParallelCrafts` | 8 | Limit of crafts at once |

## For modpacks

Choose which Blood Magic recipes the Blood Assembler may craft.

A rule looks like `[kind@]namespace:path`. `*` matches anything, and `kind` is `blood_altar` or `alchemy_table`.
Examples: `bloodmagic:altar/slate`, `bloodmagic:alchemytable/*`, `alchemy_table@*`.

**Deny always wins**, and any `allow` rule turns on whitelist behaviour.

<details>
<summary><b>Config</b></summary>

```toml
[recipe_filter]
enableBloodAltarRecipes = true
enableAlchemyTableRecipes = true
mode = "blacklist"          # or "whitelist" (empty whitelist = nothing allowed)
recipes = ["bloodmagic:altar/slate"]
showRequirementsInCraftingPlan = true   # false hides patterns that can't be crafted
```

</details>

<details>
<summary><b>Datapack</b></summary>

`data/<namespace>/bmaddon_recipe_filters/<name>.json`, reloads with `/reload`:

```json
{ "replace": false, "deny": ["bloodmagic:altar/*slate"], "allow": [] }
```

</details>

<details>
<summary><b>KubeJS</b></summary>

`kubejs/server_scripts/bmaddon.js`:

```js
ServerEvents.highPriorityData(event => {
  event.addJson('kubejs:bmaddon_recipe_filters/pack.json', {
    deny: ['bloodmagic:alchemytable/*', 'blood_altar@bloodmagic:altar/daggerofsacrifice']
  })
})
```

</details>

## Requirements

| | |
|---|---|
| Minecraft | 1.20.1 |
| Loader | [Forge](https://files.minecraftforge.net/) |
| Java | 17 |
| Required | [Blood Magic](https://www.curseforge.com/minecraft/mc-mods/blood-magic), [Applied Energistics 2](https://www.curseforge.com/minecraft/mc-mods/applied-energistics-2) |
| Optional | [JEI](https://www.curseforge.com/minecraft/mc-mods/jei) |

## Building from source

```sh
./gradlew build
```

The jar appears in `build/libs`.

## License and credits

Created by **edgemq**. Licensed under the [GNU GPL v3](LICENSE).

Found a bug? Report it on the [issue tracker](https://github.com/edgemq/BloodMagicAdditions/issues).

Thanks to the developers of Blood Magic and Applied Energistics 2. The storage cell textures are recolors of Applied Energistics 2 textures.
