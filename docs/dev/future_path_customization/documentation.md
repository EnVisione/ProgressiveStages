# Future Path: Ultimate Customization Architecture (`ProgressiveStages 4.0` on `ProgressiveCore`)

This developer roadmap specifies the evolution of **ProgressiveStages** (`neoforge-1.21.1/3.2.1`) onto the standalone **`ProgressiveCore`** library mod (`EnVisione/ProgressiveCore`), unifying the entire Progressive Suite (**ProgressiveStages**, **ProgressiveSkills**, **ProgressiveQuests**, and **ProgressiveAttributes**) under one zero-drift progression algebra while pushing ProgressiveStages' own customization even further.

---

## 1. Why Elevate `rehaul` Into `ProgressiveCore`?

`ProgressiveStages 3.2.1` pioneered the Schema 4 `rehaul` engine (`common/rehaul/`: `condition/`, `action/`, `selector/`, `value/`, `counter/`, `challenge/`, `modifier/`, `lifecycle/`, `template/`, `extension/`, `schema/`, `catalog/`). It proved that pack authors thrive when every trigger, condition, selector, formula, variable, challenge, and KubeJS/Java extension is composable and schema-driven.

However, keeping `rehaul` private inside `ProgressiveStages` creates two ceilings:
1. **Cross-Suite Duplication:** `ProgressiveSkills`, `ProgressiveQuests`, and `ProgressiveAttributes` would either duplicate the entire trigger/condition/selector/formula/action/extension stack or remain stuck with narrower, incompatible syntax.
2. **Flat Condition Composition Ceiling:** Even in `3.2.1`, many triggers are still separate special-case enum entries (`kill_with`, `biome_time`, `boss_hit_trial`), rather than true **Composable Progression Algebra** where any live state, kinetic combo, world-time condition, active horde encounter, or multiplier can be arbitrarily **merged (`while`)**, **combined (`all`)**, **branched (`any` / `/-` / `at_least` / `xor`)**, **chained (`sequence` / `combo`)**, **multiplied (`weighted`)**, and wrapped with **custom player-facing lore/progress presentation**.

By lifting and generalizing `rehaul` into standalone **`ProgressiveCore`**, `ProgressiveStages 4.0` sheds duplicate infrastructure and gains every new breakthrough automatically.

---

## 2. Clean Division of Responsibility (`ProgressiveCore` vs `ProgressiveStages 4.0`)

### Delegated to `ProgressiveCore` (Shared Across All 4 Suite Mods)
- **Unified Event, Kinetic & Simultaneous State Bus** (all vanilla + modded events, airborne/combo/kinetic flags, world-time/day/moon/weather events, block provenance, combat assist).
- **Prefix & Composite Selector Grammar** (`all:*`, `id:`, `tag:`, `mod:`, `name:`, `component:`, `component_value:`, `block_state:`, `enchantment:`, `entity_tag:`, `boss:`, `undead:`, `airborne:`, `structure_tag:`, `biome_tag:`, `kubejs:`, with `!`, `&`, `|`, and `(...)`).
- **Composable Gate Algebra** (`while` contextual merge, `all`, `any` / `/-`, `at_least`, `xor`, `sequence`, `combo`, `sustain`/`survive`, `not`, `weighted`/`multiply`, guards `reset_on`/`fail_on`/`within`/`rolling_window`/`streak`/`schedule`, and custom presentation wrappers).
- **Formula & Persisted Variable Engine** + **Unified Action Chains & Targeters** + **World Alteration & Active Encounter Directors** (wave/horde spawners, world-time global escalation, crash-safe `WorldRestorationJournal`).
- **Open Java SPI & KubeJS Extension Metadata Registry** + **Shared Visual Gate Composer** UI schema.

### Owned Exclusively by `ProgressiveStages 4.0`
`ProgressiveStages` stays laser-focused on **world-class progression gating, enforcement, and stage ownership**:
- **`StageManager` & Ownership Scopes:** Personal, team, server, slot groups (`slot_limit`, `slot_policy`), dependency modes, LuckPerms inbound/outbound sync, game-mode grants, and audited bypass APIs.
- **Enforcement & Lock Surfaces (`LockRegistry`):** Items, blocks, block overrides/replacements, fluids, entities, mob spawns, crops, pets, dimensions, regions, recipes (crafting/smelting/smithing/brewing), enchantments (`max_levels` & `selection_weights`), screens, inventory insertion (`item_into_inventory`), interactions, and commands.
- **Disclosure & Presentation:** EMI/JEI/Jade recipe & item hiding/obfuscation, ore spoofing (`OreSpoofClientState`), recipient-side chat gating & term obfuscation (`ChatMasker`), Stage Tree Map UI, Player Stage Guide, and unlock juice.
- **Structure Sessions (`StructureAccessArbitration`, `StructureSessionSpec`):** Instanced/exclusive structure access, ownership, protection, leave outcomes, and cleanup policies — now pairable with `ProgressiveCore`'s Active Encounter & Horde Directors!

---

## 3. What `ProgressiveStages 4.0` Gains Beyond `3.2.1`

### 3.1 Composable Merged, Branched & Multiplied Stage Grants/Revokes & Temporary Locks
Pack authors can write stage progression rules that were previously impossible without custom Java:

```toml
# MERGED GRANT: While inside a Stronghold, kill 5 Creepers (with custom Stage Guide lore!)
[[grants]]
id = "pack:stronghold_rite_grant"
repeat = "once"
[grants.gate]
mode = "while"
title = "Rite of the Stronghold"
description = "The ancients require 5 creeper sacrifices inside the stronghold."
icon = "minecraft:creeper_head"
progress_format = "{current}/{target} sacrifices in the stronghold"
context = { state = "in_structure", id = "minecraft:stronghold" }
do = { event = "entity_kill", target = "id:minecraft:creeper", count = 5 }
```

```toml
# BRANCHED GRANT (OR /-): Enter Stronghold OR kill 5 Creepers anywhere
[[grants]]
id = "pack:either_path_grant"
repeat = "once"
[grants.gate]
mode = "any"
description = "Discover a stronghold, or defeat 5 creepers."
branches = [
  { event = "enter_structure", id = "minecraft:stronghold" },
  { event = "entity_kill", target = "id:minecraft:creeper", count = 5 }
]
```

- **Kinetic & Combo Stage Unlocks:** Unlock a martial stage via a `combo` gate (e.g., *land 3 mid-air attacks after jumping*, or *parry -> critical hit*).
- **Gate-Driven Lock Exceptions (`[[rules]]` & `[[temporary_rules]]`):** Allow or deny items, blocks, dimensions, recipes, or chat dynamically while ANY `ProgressiveCore` Gate holds — including `world.day`, `world.moon_phase`, skill levels, quest states, or active encounters!

### 3.2 World Alteration, World-Time Stage Escalation & Active Horde Challenges
- **World-Time Stages:** Automatically grant, revoke, or escalate server/regional stages as Minecraft days advance (`world.day >= 10` -> `age_of_iron`, `world.day >= 30 && world.moon_phase == 0` -> temporary `blood_moon` stage that alters spawns, sky/fog, loot, and locks!).
- **Active Horde Survival Stage Trials:** Upgrade `[[challenges]]` onto `ProgressiveCore`'s `sustain` + `encounter` director (e.g., *survive 50 seconds inside a Stronghold while escalating zombie waves spawn around you, locking exit doors temporarily and restoring the arena cleanly on finish or failure*).

### 3.3 Native Cross-Suite Awareness (Zero Reflection Glue)
Because all four mods publish states, events, and actions into `ProgressiveCore`:
- **With `ProgressiveSkills`:** Gate stages on skill levels, breakthroughs, classes, or spell ranks; lock specific Iron's Spellbooks or custom Progressive Spells behind stages; grant Skill XP, spells, or breakthroughs directly inside stage `actions`.
- **With `ProgressiveQuests`:** Gate stages on quest/chapter completions or unlock quests/chapters directly from stages with live retroactive evaluation.
- **With `ProgressiveAttributes`:** Replace Stages' static `[attributes]` / `AffinityProfile` modifiers with full `ProgressiveAttributes` integration — letting stages grant conditional combat modifiers (e.g. undead-only or airborne-only bonuses), anatomical body-part caps (`hands` / `legs`), and Pehkui/native physical scaling!

### 3.4 Shared Visual Gate Composer in `editor-ui`
Upgrade ProgressiveStages' localhost web editor (`editor-ui/`) to embed `ProgressiveCore`'s shared **Visual Gate Composer**:
- Drag a State block onto an Event block to **Merge (`while`)**, stack to **Combine (`all`)**, split to **Branch (`any` / `/-`)**, chain into `sequence` / `combo`, attach **Multipliers**, **Reset Guards**, or **Active Horde Encounters**, and customize the Stage Guide title/description/progress format visually.
- Automatically inspect and configure extensions registered by **ProgressiveSkills**, **ProgressiveQuests**, **ProgressiveAttributes**, Java plugins, and KubeJS scripts in the exact same UI.

---

## 4. Phased Migration Plan (`3.2.1` -> `4.0.0`)

| Phase | Deliverable |
| :--- | :--- |
| **Phase 1 — `ProgressiveCore` Dependency & Domain Bridge** | Add standalone `ProgressiveCore` dependency, register `stage_owned` / `stage_count` / `stage_held_for` states, `stage_granted` / `stage_revoked` events, and `grant_stage` / `revoke_stage` actions into `ProgressiveCore`. |
| **Phase 2 — Replace `common/rehaul/` Internals With `ProgressiveCore`** | Delegate `ConditionRegistry`, `ActionRegistry`, `SelectorMatcherRegistry`, `FormulaCompiler`, `VariableStore`, `WindowCounterStore`, `ChallengeEngine`, `TemplateEngine`, and `ExtensionMetadataRegistry` to `ProgressiveCore` while preserving `ProgressiveStagesAPI` & `ProgressiveStagesRehaulAPI` shims. |
| **Phase 3 — World-Time Escalation, Horde Encounters & Cross-Suite Wiring** | Wire `sustain` + `encounter` horde directors into `[[challenges]]` and Structure Sessions, enable world-time stage escalation, and connect `ProgressiveAttributes` conditional/body-part modifiers into stage rewards & affinity profiles. |
| **Phase 4 — Shared Visual Gate Composer & Full Verification** | Embed the shared Gate Composer in `editor-ui/`, run full backward-compatibility verification against all `3.0`–`3.2.1` Schema 3 & Schema 4 stage packages, and verify all GameTests + EMI/JEI/LuckPerms compat suites. |

### Backward Compatibility Guarantee
Every existing `3.x` single-file stage (`schema = 3`) and three-file package (`schema = 4`: `stage.toml`, `rules.toml`, `progression.toml`) will compile automatically into `ProgressiveCore` Gate & Action IR with zero breaking changes to existing modpacks, player saves, or `StageId` contracts.
