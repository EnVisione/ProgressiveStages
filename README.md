<img src="src/main/resources/progressivestages.png" alt="ProgressiveStages logo" width="112" height="112">

# ProgressiveStages

Build progression for a Minecraft modpack. Decide what players can craft, use, or access, and what they need to do to unlock it. Create your stages in the browser editor or write them in TOML.

**Minecraft 1.21.1 · NeoForge 21.1 · Java 21**

[CurseForge](https://www.curseforge.com/minecraft/mc-mods/progressivestages) · [Modrinth](https://modrinth.com/mod/progressivestages) · [Wiki](https://github.com/EnVisione/ProgressiveStages/wiki) · [Discord](https://discord.gg/Y8NZsNSxMd)

## Install and play

1. Download a release for Minecraft 1.21.1 and NeoForge. Install the same ProgressiveStages JAR in the server and client `mods/` folders.
2. Start Minecraft and open a world. A fresh setup generates the main config and showcase stages under `config/progressivestages/`.
3. Run `/stage` to open the progression map. Select a stage and use its gold `?` when unlock help is available.

## Create your first stage

1. Run `/pstages editor` as an operator with permission level 3. Minecraft opens the editor in your browser.
2. Select a showcase stage or create one. In **Setup**, name it and choose its prerequisites. In **Rules**, select what it locks. In **Progression**, choose how players earn it.
3. Click **Apply changes**. Test with a player who does not own the stage, then earn it and verify that the content unlocks.

If you prefer TOML, stage definitions live under `config/progressivestages/stages/`. After editing them, run `/progressivestages validate` and `/progressivestages reload` from an operator account.

## What you can build

- Gate recipes, blocks, items, dimensions, structures, and interactions behind stages.
- Unlock stages through triggers, quests, purchases, commands, or scripts. Set progression per player, team, or server.
- Write unlock hints for the progression map and configure stage rewards.
- Gate player chat, obfuscate terms for recipients who lack a stage, or grant a personal stage while a player is in a specific game mode. See the [chat and game mode setup guide](https://github.com/EnVisione/ProgressiveStages/wiki/Chat-and-Game-Mode-Rules-3.2.0).
- Use optional integrations including FTB Quests, FTB Teams, KubeJS, JEI, EMI, and LuckPerms.

## Guides and support

| I want to… | Start here |
| --- | --- |
| Look up a command, rule, or TOML field | [Technical reference](https://github.com/EnVisione/ProgressiveStages/blob/neoforge-1.21.1/3.2.0/DOCUMENTATION.md) |
| Copy a complete stage | [Diamond stage example](https://github.com/EnVisione/ProgressiveStages/blob/neoforge-1.21.1/3.2.0/examples/reference/diamond_stage.toml) |
| Replace locked ore or other blocks, or configure player hints | [Block overrides and stage guides](https://github.com/EnVisione/ProgressiveStages/blob/neoforge-1.21.1/3.2.0/docs/troubleshooting/documentation.md) |
| Stop actions inside a structure or control entry | [Structure rules](https://github.com/EnVisione/ProgressiveStages/blob/neoforge-1.21.1/3.2.0/docs/structures/rules/documentation.md) |
| Browse all guides | [Documentation index](https://github.com/EnVisione/ProgressiveStages/blob/neoforge-1.21.1/3.2.0/docs/README.md) |
| Report a problem | [GitHub Issues](https://github.com/EnVisione/ProgressiveStages/issues) |

For bug reports, include the ProgressiveStages and NeoForge versions, steps to reproduce, and the relevant config and log.

## Build from source

For the current release source, use the [NeoForge 1.21.1 / 3.2.0 branch](https://github.com/EnVisione/ProgressiveStages/tree/neoforge-1.21.1/3.2.0).

Use Java 21. Run `./gradlew build` and find the mod JAR under `build/libs/`. The [build and test guide](https://github.com/EnVisione/ProgressiveStages/blob/neoforge-1.21.1/3.2.0/docs/testing/documentation.md) covers editor builds and gameplay verification.

All rights reserved.
