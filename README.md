<div align="center">

<img src="docs/images/banner.png" alt="BloodMagic AE2 Addition">

[![Minecraft](https://img.shields.io/badge/Minecraft-26.1.2-4c9a2a?style=for-the-badge)](https://www.minecraft.net/)
[![Loader](https://img.shields.io/badge/Loader-NeoForge-e07b39?style=for-the-badge)](https://neoforged.net/)
[![License](https://img.shields.io/badge/License-GPLv3-3b6ea5?style=for-the-badge)](LICENSE)
[![Download](https://img.shields.io/badge/Download-CurseForge-b3202c?style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/bmaddon)

**Automate NeoVitae crafting with Applied Energistics 2.**

[Quick start](#quick-start) • [Machines](#machines) • [Storage cells](#storage-cells) • [Recipes](#recipes) • [Configuration](#configuration) • [For modpacks](#for-modpacks)

Other versions: [1.20.1](https://github.com/edgemq/BloodMagicAdditions/tree/1.20.1) • [1.21.1](https://github.com/edgemq/BloodMagicAdditions/tree/1.21.1-independent) • **26.1.2**

</div>

---

> [!NOTE]
> This is a beta build. Please report problems on the [issue tracker](https://github.com/edgemq/BloodMagicAdditions/issues).

Order Ara Vitae and Tabula Vitae items straight from your ME terminal. The addon makes Essentia Vitae from energy, stores it in your network and crafts with it, while altar tiers still matter.

```mermaid
flowchart LR
    FE([Forge Energy]) --> G[Blood Generator]
    G -->|Essentia Vitae| ME[(ME network)]
    ME -->|items + Essentia Vitae| A[Blood Assembler]
    A -->|results| ME
```

## Highlights

- **No physical altar needed.** The Blood Assembler runs Ara Vitae and Tabula Vitae recipes by itself, and Tabula Vitae recipes need no Blood Orb.
- **Blood from energy.** The Blood Generator turns Forge Energy into Essentia Vitae.
- **Huge dedicated cells.** From 1M to 2048M, and they fill before other storage.
- **Clear answers.** If something can't be crafted, the AE2 crafting plan tells you why.
- **Modpack friendly.** Block or allow recipes through the config, datapacks or KubeJS.
- **In-game guide** in the NeoVitae book. Available in English, Russian and Simplified Chinese.

## Quick start

1. Place a **Blood Generator** and give it Forge Energy.
2. Move the Essentia Vitae into your network with an ME Import Bus, or put an ME Interface next to the generator.
3. Store it in an **Essentia Vitae Storage Cell** or any AE2 fluid cell.
4. Put a blank **Blood Pattern** into a Pattern Encoding Terminal in **Processing** mode, lay out the recipe and press **Encode**.
5. Connect a **Blood Assembler** to the network, then insert the pattern and the Tier Card your recipe needs.
6. Order the item from your ME terminal.

> [!TIP]
> The generator pushes Essentia Vitae into any adjacent block that accepts fluids. If you use an Import Bus, keep tanks and altars away from it or set `autoOutput = false`.

## Machines

### Blood Generator

Turns Forge Energy into Essentia Vitae: by default **10 mB per tick for 1,000 FE** (200 mB per second). It doesn't take upgrade cards, but its speed can be changed in the [config](#configuration).

### Blood Assembler

Works as its own AE2 pattern provider and holds up to **9 patterns** and **9 upgrade cards**. Items and Essentia Vitae come from the network, and the results go back into it.

| | Card | Effect |
|:-:|---|---|
| <img src="docs/images/tier_2.png" width="24" alt=""> <img src="docs/images/tier_3.png" width="24" alt=""> <img src="docs/images/tier_4.png" width="24" alt=""> <img src="docs/images/tier_5.png" width="24" alt=""> | Tier Cards II–V | Raise the altar tier. Without a card it is tier I, and only the highest card counts |
| <img src="docs/images/speed.png" width="24" alt=""> | Blood Speed Card | Faster crafts, equal to 4 AE2 Acceleration Cards |
| | AE2 Acceleration Card | Faster crafts, up to 4 cards |
| <img src="docs/images/parallel.png" width="24" alt=""> | Parallel Processing Card | 2 crafts at once per card, up to 8 with four cards (1 without any) |

### <img src="docs/images/pattern.png" width="28" alt=""> Blood Patterns

Blood Patterns replace AE2 processing patterns for Ara Vitae and Tabula Vitae recipes. **Shift + right click** clears an encoded pattern.

### One-click encoding from JEI

AE2 has no JEI support on this version, so the addon brings its own **+** button for Ara Vitae and Tabula Vitae recipes.
Put a blank Blood Pattern into the terminal, press **+** in JEI, then **Encode**.

### Why can't it craft?

If an assembler holds a pattern it can't run, the AE2 crafting plan shows the reason, for example `⚠ Blood Lantern: needs Ara Vitae Tier III`.

## Storage cells

ME cells that hold **only Essentia Vitae**:

| 1M | 4M | 16M | 64M | 128M | 256M | 1024M | 2048M |
|:-:|:-:|:-:|:-:|:-:|:-:|:-:|:-:|
| <img src="docs/images/cell_1m.png" width="40" alt=""> | <img src="docs/images/cell_4m.png" width="40" alt=""> | <img src="docs/images/cell_16m.png" width="40" alt=""> | <img src="docs/images/cell_64m.png" width="40" alt=""> | <img src="docs/images/cell_128m.png" width="40" alt=""> | <img src="docs/images/cell_256m.png" width="40" alt=""> | <img src="docs/images/cell_1024m.png" width="40" alt=""> | <img src="docs/images/cell_2048m.png" width="40" alt=""> |

- 1M is 1,000,000 bytes, and one byte holds 8 buckets.
- At equal priority they fill **before any other storage**. A storage with a higher priority still goes first.
- They accept the Overflow Destruction Card, which deletes Essentia Vitae once the cell is full.

## Recipes

<details>
<summary><b>Machines and patterns</b></summary>

| Item | How to make it |
|---|---|
| Blood Generator | Crafting table: AE2 Dense Energy Cell in the middle, Reinforced Rune of Self Sacrifice in the top corners, Reinforced Rune of Sacrifice in the bottom corners, Tabula Ampoule on the four sides |
| Blood Assembler | Ara Vitae tier IV: AE2 Molecular Assembler + 20,000 mB |
| Blood Pattern | Crafting table: AE2 Blank Pattern surrounded by 4 × Weak Blood Shard |

</details>

<details>
<summary><b>Upgrade cards</b> (made in the Ara Vitae)</summary>

| | Card | Input | Altar tier | Essentia Vitae, mB |
|:-:|---|---|:-:|--:|
| <img src="docs/images/tier_2.png" width="24" alt=""> | Tier Card II | Capacity Rune | I | 2,000 |
| <img src="docs/images/tier_3.png" width="24" alt=""> | Tier Card III | Tier Card II | II | 5,000 |
| <img src="docs/images/tier_4.png" width="24" alt=""> | Tier Card IV | Tier Card III | III | 10,000 |
| <img src="docs/images/tier_5.png" width="24" alt=""> | Tier Card V | Tier Card IV | IV | 20,000 |
| <img src="docs/images/parallel.png" width="24" alt=""> | Parallel Processing Card | AE2 Capacity Card | II | 5,000 |
| <img src="docs/images/speed.png" width="24" alt=""> | Blood Speed Card | AE2 Acceleration Card | III | 10,000 |

</details>

<details>
<summary><b>Storage cells</b></summary>

A cell is an **ME Fluid Cell Housing + component**. Each component is built around an Engineering Processor from components of the previous size.

| Component | Previous component | Tabulae |
|---|---|---|
| 1M | 4 × AE2 256k ME Storage Component | 4 × Tabula Animata |
| 4M | 4 × 1M | 4 × Tabula Animata |
| 16M | 4 × 4M | 4 × Tabula Spiritus |
| 64M | 4 × 16M | 4 × Tabula Spiritus |
| 128M | 2 × 64M | 6 × Tabula Aetherea |
| 256M | 2 × 128M | 6 × Tabula Aetherea |
| 1024M | 4 × 256M | 4 × Tabula Aetherea |
| 2048M | 2 × 1024M | 6 × Tabula Aetherea |

</details>

## Configuration

Everything is in `config/bmaddon-common.toml`. The most useful options:

| Section | Option | Default | What it does |
|---|---|--:|---|
| `blood_generator` | `lifeEssencePerOperation` | 10 | Essentia Vitae made per operation, in mB |
| `blood_generator` | `energyPerOperation` | 1000 | FE used per operation |
| `blood_generator` | `workIntervalTicks` | 1 | Ticks between operations |
| `blood_generator` | `autoOutput` | true | Push Essentia Vitae into adjacent blocks |
| `blood_altar_assembler` | `baseCraftTimeTicks` | 200 | Craft time without cards |
| `blood_altar_assembler` | `lifeEssenceMultiplier` | 1.0 | Essentia Vitae cost multiplier |
| `blood_altar_assembler` | `maxParallelCrafts` | 8 | Limit of crafts at once |

## For modpacks

Choose which NeoVitae recipes the Blood Assembler may craft.

A rule looks like `[kind@]namespace:path`. `*` matches anything, and `kind` is `blood_altar` (Ara Vitae) or `alchemy_table` (Tabula Vitae).
Examples: `neovitae:ara_vitae/blood_lantern`, `neovitae:alchemytable/*`, `alchemy_table@*`.

**Deny always wins**, and any `allow` rule turns on whitelist behaviour.

<details>
<summary><b>Config</b></summary>

```toml
[recipe_filter]
enableBloodAltarRecipes = true
enableAlchemyTableRecipes = true
mode = "blacklist"          # or "whitelist" (empty whitelist = nothing allowed)
recipes = ["neovitae:ara_vitae/blood_lantern"]
showRequirementsInCraftingPlan = true   # false hides patterns that can't be crafted
```

</details>

<details>
<summary><b>Datapack</b></summary>

`data/<namespace>/bmaddon_recipe_filters/<name>.json`, reloads with `/reload`:

```json
{ "replace": false, "deny": ["neovitae:ara_vitae/*_tool"], "allow": [] }
```

</details>

<details>
<summary><b>KubeJS</b></summary>

`kubejs/server_scripts/bmaddon.js`:

```js
ServerEvents.highPriorityData(event => {
  event.addJson('kubejs:bmaddon_recipe_filters/pack.json', {
    deny: ['neovitae:alchemytable/*', 'blood_altar@neovitae:ara_vitae/blood_lantern']
  })
})
```

</details>

## Requirements

| | |
|---|---|
| Minecraft | 26.1.2 |
| Loader | [NeoForge](https://neoforged.net/) |
| Java | 25 |
| Required | [NeoVitae](https://www.curseforge.com/minecraft/mc-mods/neovitae), [Applied Energistics 2](https://www.curseforge.com/minecraft/mc-mods/applied-energistics-2) |
| Optional | [JEI](https://www.curseforge.com/minecraft/mc-mods/jei) |

## Building from source

```sh
./gradlew build
```

The jar appears in `build/libs`.

## License and credits

Created by **edgemq**, Chinese translation by [ChuijkYahus](https://github.com/ChuijkYahus). Licensed under the [GNU GPL v3](LICENSE).

Thanks to the developers of NeoVitae and Applied Energistics 2. The storage cell textures are recolors of Applied Energistics 2 textures.
