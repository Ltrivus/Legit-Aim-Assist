<div align="center">

# Advanced Aim Assist

<img width="120" height="120" alt="logo" src="https://github.com/user-attachments/assets/d9a1c1e3-5c51-41c3-86cc-514698984df3" />

**Legit Edition**

An advanced, pro-grade ghost client aim assist addon for
[Meteor Client](https://meteorclient.com) — engineered for **strict anti-cheat environments** (Grim, Vulcan) and **100% natural, humanized PvP performance**.

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11%20%7C%2026.3-62B47A?style=flat-square)](https://minecraft.net)
[![Fabric](https://img.shields.io/badge/Fabric%20Loader-0.18.2%2B-DBB69A?style=flat-square)](https://fabricmc.net)
[![Meteor](https://img.shields.io/badge/Meteor-SNAPSHOT-9146FF?style=flat-square)](https://meteorclient.com)
[![JDK](https://img.shields.io/badge/JDK-25-orange?style=flat-square)](https://adoptium.net)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg?style=flat-square)](LICENSE)

[![GitHub Stars](https://img.shields.io/github/stars/FaydevOps/Advanced-Aim-Assist?style=flat-square&color=yellow)](https://github.com/FaydevOps/Advanced-Aim-Assist/stargazers)
[![GitHub Issues](https://img.shields.io/github/issues/FaydevOps/Advanced-Aim-Assist?style=flat-square)](https://github.com/FaydevOps/Advanced-Aim-Assist/issues)
[![GitHub Last Commit](https://img.shields.io/github/last-commit/FaydevOps/Advanced-Aim-Assist?style=flat-square)](https://github.com/FaydevOps/Advanced-Aim-Assist/commits/main)
[![PayPal](https://img.shields.io/badge/Donate-PayPal-00457C?style=flat-square&logo=paypal&logoColor=white)](https://paypal.me/FaycraxE)

</div>

---

## 📖 Table of Contents

- [Why Advanced Aim Assist?](#-why-advanced-aim-assist)
- [What's New — Multi-Target Update](#-whats-new--multi-target-update)
- [Addon Flowchart](#addon-flowchart)
- [Core Features](#-core-features)
    - [Targeting](#targeting)
    - [Humanization](#humanization)
    - [Anti-Cheat Safety](#anti-cheat-safety)
    - [Visuals](#visuals)
    - [Integration](#integration)
- [Quick Start](#-quick-start)
- [Requirements](#-requirements)
- [Building](#-building)
- [Installing](#-installing)
- [Presets](#-presets)
- [Configuration Reference](#%EF%B8%8F-configuration-reference)
    - [General](#general)
    - [Pro Settings](#pro-settings)
    - [Humanization Settings](#humanization-settings)
    - [Targeting Settings](#targeting-settings)
    - [Multi-Target Settings](#multi-target-settings)
    - [Checks](#checks)
    - [Render](#render)
- [Multi-Target PvP Tips](#-multi-target-pvp-tips)
- [FAQ](#-faq)
- [Troubleshooting](#-troubleshooting)
- [Support the Project](#-support-the-project)
- [Changelog](#-changelog)
- [Contributing](#-contributing)
- [License & Disclaimer](#-license--disclaimer)

---

## 🎯 Why Advanced Aim Assist?

There are many aim assist addons for Meteor. Here's what sets this one apart:

| Feature                            | Typical addons              | **Advanced Aim Assist**                            |
| ---------------------------------- | --------------------------- | -------------------------------------------------- |
| Target selection                   | Closest only                | **Threat-weighted score** (distance / angle / HP)  |
| Rotation output                    | Overwrites camera           | **Additive pull** — coexists with your mouse       |
| Anti-cheat handling                | Optional GCD rounding       | **GCD grid enforced on every delta**               |
| Target switching                   | Instant snap                | **Eased 6-tick blend** (human flick pattern)       |
| Micro-movement                     | White noise jitter          | **Multi-frequency noise** (~0.02°, below AC heuristics) |
| Hitbox targeting                   | Fixed pixel                 | **Organic roaming** inside the BoundingBox         |
| Public API                         | ❌                          | ✅ **`getAimAngles()`** for KillAura & friends    |
| Strict player-only                 | ⚠️ Often includes mobs      | ✅ Only `PlayerEntity`                            |

> [!NOTE]
> This addon is designed as a **legit / ghost client** assist — it never
> overwrites your absolute camera rotation, so it can be used alongside
> normal gameplay without visual fight conflicts.

---

## 🆕 What's New — Multi-Target Update

- **Threat-Based Scoring** — Target selection weighs **distance (40%)**, **view angle (30%)**, **target health (20%)**, plus a **10% proximity bonus** for enemies within 3 blocks. The crosshair locks onto the *most dangerous* enemy, not just the nearest one.
- **Smooth Target Transitions** — Switching targets uses an **ease-in blend over 6 ticks**, mirroring a natural human flick. Overshoot is suppressed during the transition so the crosshair never snaps.
- **Improved Sticky Targeting** — The current target is retained while valid, eliminating suspicious switches.
- **Natural Cycle Mode** — Opt-in target cycling with configurable cooldown and the same eased transition.
- **Smart Prioritization** — Enemies closer than 3 blocks receive a threat-score bonus.
- **Ready-Made Presets** — Six importable configs for different situations, see [Presets](#-presets).
- **New Target Marker** — Smooth lock-on animation, rotating comet arcs, glow, and a scan that sweeps the target from feet to head.
- **Full 360° FOV Slider** — The `fov` slider now covers the whole range.

---

## addon flowchart

<div align="center">

<img width="2809" height="18085" alt="diagram" src="https://github.com/user-attachments/assets/a6685a75-06f6-40dd-97d5-b8821e8219cd" />

*diagram explaining how the add-on works*

</div>

---

## ✨ Core Features

### Targeting

- **Strict Player-Only Targeting** — Exclusively targets `PlayerEntity` instances. Mobs, animals, villagers, and NPCs are ignored.
- **Multi-Target Selection** — Threat-scored `Closest` / `Cycle` modes with sticky locking and hysteresis.
- **Euclidean Closest Selection** — Closest opponent by Euclidean distance from player eyes, with unlock-range hysteresis.
- **Freedom Hitbox Roaming** — The aim point drifts organically inside the target's `BoundingBox` (Head / Body / Feet) instead of locking to a fixed pixel.

### Humanization

- **Deep Ease-Out Damping** — Smooth deceleration curve approaching the target with zero micro-pauses.
- **Multi-Frequency Micro-Noise** — Microscopic variation (~`0.02°`), deliberately kept below the detection thresholds of advanced heuristic anti-cheats.
- **Sine Fade-In Target Switch Ramp** — Eliminates hook jerks and micro-jumps on target acquisition.
- **Additive Pull Assist** — Never overwrites absolute camera rotation; the user's mouse and the assist coexist without conflict.

### Anti-Cheat Safety

- **GCD Sensitivity Grid Bypass** — Exact mouse-sensitivity GCD rounding (~`0.0055°`) matching the client-side movement check, applied to **every** smoothed delta before it reaches the player rotation.
- **Manual Mouse Override Threshold** — Yields control back to the user when they steer away from the target beyond `escape-angle`.

### Visuals

- **Animated Target Marker** — Follows the target smoothly at any frame rate, closes in on lock and fades out on release.
- **Fully Configurable** — Colors, radius, height, resolution, and fill / outline / both.

### Integration

- **Public `getAimAngles()` API** — Clean rotation provider for external modules (KillAura, etc.) without duplicating logic.

---

## ⚡ Quick Start

```text
1. Drop Meteor Client + the addon jar for your Minecraft version into .minecraft/mods
2. Launch the Fabric profile for that version
3. Enable via GUI (Combat → Advanced Aim Assist) or run .toggle advanced-aim-assist
4. Optional: paste a preset from configs/ into the module window (Ctrl+V)
```

---

## ✅ Requirements

| Requirement        | Version                 | Notes                                                 |
| ------------------ | ----------------------- | ----------------------------------------------------- |
| **Minecraft**      | `1.21.11` or `26.3`     | Use the addon jar made for your version               |
| **Fabric Loader**  | `0.18.2` / `0.19.5`     | For Minecraft `1.21.11` / `26.3`                      |
| **Fabric API**     | matching your version   | Optional — Meteor Client does not require it          |
| **Meteor Client**  | matching your version   | `1.21.11-SNAPSHOT` or `26.3-SNAPSHOT`                 |
| **Java**           | `21` / `25`             | To play on `1.21.11` / `26.3`                         |
| **JDK**            | `25` (Temurin/Adoptium) | Required to build from source only                    |
| **OS**             | Windows / Linux / macOS | Anything that runs Fabric                             |

> [!IMPORTANT]
> Mismatched Meteor versions are the **#1 cause of startup crashes**. Always
> update Meteor Client *before* updating the addon.

---

## 🔨 Building

```bash
# 1. Clone the repository
git clone https://github.com/FaydevOps/Advanced-Aim-Assist.git
cd Advanced-Aim-Assist

# 2. Verify your JDK
java -version   # must report 25.x

# 3. Build (Linux / macOS)
./gradlew build

# 3. Build (Windows)
gradlew.bat build
```

One build compiles every supported version:

```text
versions/1.21.11/build/libs/advanced-aim-assist-1.1.0+mc1.21.11.jar
versions/26.3/build/libs/advanced-aim-assist-1.1.0+mc26.3.jar
```

To build only one, run `./gradlew :26.3:build`.

Use the **jar without the `-sources` / `-dev` suffix**. If Gradle fails with a
dependency error, run `./gradlew --refresh-dependencies build`.

---

## 📥 Installing

1. Install **Fabric Loader** for your Minecraft version (`1.21.11` or `26.3`).
2. Download **Fabric API** and **Meteor Client** for the same version.
3. Place all three jars into your mods folder:

   ```text
   .minecraft/mods/
   ├── fabric-api-<version>.jar
   ├── meteor-client-<minecraft>-SNAPSHOT.jar
   └── advanced-aim-assist-1.1.0+mc<minecraft>.jar
   ```

4. Launch the **Fabric** profile for that version.
5. Open the Meteor GUI (default `Right Shift`) → **Combat** → **Advanced Aim Assist**, or run:

   ```text
   .toggle advanced-aim-assist
   ```

> [!TIP]
> If the module does not appear in the GUI, check that the addon
> jar, Meteor and Minecraft are all for the same version.

---

## 🎛 Presets

Ready-made setups live in [`configs/`](configs/README.md). Copy the content of a
file, open the module's settings window, and press the paste button or `Ctrl+V`.

| Preset | Use it for |
| --- | --- |
| [Practice](configs/practice.txt) | Singleplayer and private test worlds |
| [Soft assist](configs/soft-assist.txt) | A light pull that is easy to override |
| [Duel 1v1](configs/duel-1v1.txt) | One opponent at close range |
| [Team fight](configs/team-fight.txt) | Several opponents, lowest health first |
| [PvE mobs](configs/pve-mobs.txt) | Common hostile mobs only |
| [High ping](configs/high-ping.txt) | High-latency connections |

> [!IMPORTANT]
> Importing replaces all current settings of the module. Copy your own config
> first if you want to keep it.

---

## ⚙️ Configuration Reference

Settings are stored in `meteor-client/modules.nbt` and can be edited in the GUI
or via chat:

```text
.settings advanced-aim-assist horizontal-speed 140
.settings advanced-aim-assist multi-target-mode Cycle
```

### General

| Setting | Default | Description |
| --- | --- | --- |
| `aim-mode` | `Client` | `Client` and `Assist` behave the same and move the camera. `Silent` is server-side only |
| `only-when-clicking` | `true` | Act only while left-click is held |
| `weapon-only` | `true` | Act only with a sword, axe, trident or mace in hand |
| `range` | `4.0` | Maximum distance to the aim point, in blocks |
| `horizontal-speed` | `160` | Peak horizontal speed, in degrees per second |
| `vertical-speed` | `80` | Peak vertical speed, in degrees per second |
| `fov` | `140` | Full activation cone in degrees. `140` means 70° to each side, `360` disables the check |
| `gcd-fix` | `true` | Align rotation steps to the mouse sensitivity grid |
| `prediction` | `true` | Aim ahead of moving targets |
| `prediction-ticks` | `2` | Base lookahead. Latency is added, up to 5 ticks in total |
| `auto-attack` | `false` | Attack when the crosshair is within 4° of the aim point and the cooldown is full |

### Pro Settings

| Setting | Default | Description |
| --- | --- | --- |
| `sticky-glue-strength` | `0.70` | Higher values correct the aim faster |
| `micro-magnetism` | `0.05` | Currently has no effect |

### Humanization Settings

| Setting | Default | Description |
| --- | --- | --- |
| `smoothness` | `0.40` | Higher values are slower and softer |
| `arc-curvature` | `0.04` | Sideways variation in the aim path |
| `micro-overshoot` | `false` | Sometimes overshoot slightly on large movements |
| `human-variation` | `0.004` | Amplitude of small aim variations |
| `jitter-intensity` | `1.0` | Scales aim noise. `0` gives the steadiest aim |
| `hitbox-roaming-intensity` | `0.03` | Drift of the aim point inside the hitbox |
| `escape-angle` | `80` | Angle at which the current target is released, in degrees |
| `realistic-timing` | `true` | Wait a short reaction time on each new target |
| `reaction-time-min` | `25` | Shortest reaction time, in ms |
| `reaction-time-max` | `60` | Longest reaction time, in ms |

### Targeting Settings

| Setting | Default | Description |
| --- | --- | --- |
| `hitbox-target` | `Head` | `Head`, `Body`, `Feet` or `Random` |
| `entities` | empty | Empty targets players only. Otherwise only the listed types are targeted, so add players if you want both |
| `target-npcs` | `false` | Allow villagers and wandering traders |
| `ignore-friends` | `true` | Skip players on your Meteor friends list |
| `ignore-invisible` | `true` | Skip invisible entities |
| `priority` | `Closest` | `Closest`, `LowestHealth` or `Angle`. Used only when `multi-target` is off |
| `sticky-target` | `true` | Hold the current target while it stays valid. Ignored in `Cycle` mode |
| `unlock-range` | `5.5` | Distance that releases a sticky target. Never less than `range` + 0.5 |

### Multi-Target Settings

| Setting | Default | Description |
| --- | --- | --- |
| `multi-target` | `true` | Choose targets with `multi-target-mode` instead of `priority` |
| `multi-target-mode` | `Closest` | `Closest`, `LowestHealth`, `Angle` or `Cycle` |
| `switch-cooldown` | `4` | Minimum ticks between target switches |
| `cycle-time` | `40` | Ticks on each target in `Cycle` mode |

### Checks

| Setting | Default | Description |
| --- | --- | --- |
| `through-walls` | `false` | Allow targets behind blocks |
| `require-attack-cooldown` | `false` | Assist only when the attack cooldown is full |

### Render

| Setting | Default | Description |
| --- | --- | --- |
| `target-circle` | `true` | Draw the animated marker around the target |
| `circle-shape-mode` | `Both` | Fill, outline or both |
| `circle-fill-color` | red, alpha 40 | Fill color |
| `circle-outline-color` | red, alpha 220 | Outline color |
| `circle-radius` | `0.55` | Ring radius, in blocks |
| `circle-segments` | `32` | Higher values make a rounder ring |
| `circle-height` | `0.02` | Height above the target's feet, in blocks |

---

## 🎮 Multi-Target PvP Tips

- **Keep `sticky-target` on.** Constant target flipping is the single most obvious
  signature of an assist. Sticky locking makes your crosshair behave like a
  human who committed to a fight.
- **Lower `horizontal-speed` in 1v1s.** `100 – 140` feels natural in duels;
  raise it toward `200` only in crowded team fights where tracking matters
  more than subtlety.
- **Prefer `Closest` in open areas**, `Cycle` in box fights or when cleaning up
  low-HP players behind cover.
- **Lower `escape-angle` if you flick a lot.** A value that is too high
  makes the assist feel like it is "fighting" your mouse.
- **Leave `gcd-fix` enabled at all times** — it is the main reason this
  addon stays under Grim/Vulcan rotation checks.
- **Tune `jitter-intensity` down, not up.** The default is already subtle;
  increasing it makes the aim shakier without improving feel.
- **Test on a practice server first.** Aim behaviour depends heavily on your
  in-game sensitivity — retune after changing it.

---

## ❓ FAQ

**Does this work on servers with Grim or Vulcan?**
The addon is engineered around strict rotation checks (GCD grid, additive-only
pull, sub-threshold noise), but **no addon can guarantee safety**. Use at your
own risk.

**Will it conflict with my KillAura / other combat modules?**
No. Rotation output is additive and exposes `getAimAngles()`, so external
modules can consume the same angles instead of fighting over the camera.

**Does it target mobs, animals or NPCs?**
Not by default. Add mobs to `entities`, or enable `target-npcs` for villagers and
wandering traders.

**Why does the crosshair feel slow to reach the target?**
That is the ease-out damping working as intended. Lower `smoothness` or raise
`horizontal-speed` slightly if you want a faster pull.

**Can I use it in singleplayer / LAN?**
Yes, it works anywhere the client runs — but it is pointless in singleplayer.

**Does it change my sensitivity or FOV?**
No. It never writes to your options or absolute camera rotation.

**Is there a Fabric version for older Minecraft releases?**
Only `1.21.11` and `26.3` are currently maintained.

**Will my config survive an update?**
Yes — settings are stored by name in `modules.nbt`. Renamed
settings fall back to defaults.

---

## 🛠 Troubleshooting

| Symptom                                   | Cause / Fix                                                                 |
| ----------------------------------------- | --------------------------------------------------------------------------- |
| Module missing from the Combat category   | The addon, Meteor and Minecraft must all be for the same version.           |
| Game crashes on launch                    | Duplicate/older addon jar in `mods/`, or wrong Fabric API version.          |
| `NoSuchMethodError` in the log            | Addon built against a different Meteor snapshot than the one installed.     |
| Assist does nothing                       | Hold left-click with a melee weapon (`only-when-clicking`, `weapon-only`), then check `range`/`fov`. |
| Changing `priority` does nothing          | Turn off `multi-target`, or use `multi-target-mode` instead.                |
| Pasting a preset does nothing             | Copy the whole file and paste it in this module's own window.               |
| Crosshair jitters noticeably              | Lower `horizontal-speed`, raise `smoothness`, reduce `jitter-intensity`.    |
| Assist "fights" your mouse                | Lower `escape-angle` so manual input takes over sooner.                     |
| Target keeps switching in team fights     | Enable `sticky-target`, raise `switch-cooldown`, or use `Closest` mode.     |
| Rotation flagged by anti-cheat            | Confirm `gcd-fix` is enabled and lower `horizontal-speed`.                  |
| Settings not saving                       | Close the game cleanly; Meteor writes config on shutdown.                   |

**Reporting a bug?** Include: full `latest.log`, Minecraft/Fabric/Meteor
versions, your config code (copy button in the module window), and reproduction steps.

---

## 💖 Support the Project

- ⭐ **Star the repository** — it directly helps visibility.
- 🐛 **Report issues** with logs and steps to reproduce.
- 💡 **Suggest features** via GitHub Discussions.
- ☕ **Donate:** [paypal.me/FaycraxE](https://paypal.me/FaycraxE)

---

## 📜 Changelog

### `1.1.0` — Multi-Version Update
- Added support for **Minecraft 26.3**, next to `1.21.11`.
- Added six importable **presets** in [`configs/`](configs/README.md).
- Reworked the **target marker**: smooth movement, lock-on and fade-out
  animation, comet arcs, glow and vertical scan.
- The `fov` slider now reaches **360°**.
- Fixed `multi-target-mode`: `Closest`, `LowestHealth` and `Angle` now take
  effect. While `multi-target` is on, they replace `priority`.
- Fixed `Cycle` mode, which was blocked by `sticky-target`.

### `1.0.0` — Multi-Target Update
- Added **threat-based target scoring** (distance 40% / angle 30% / HP 20% /
  proximity bonus 10%).
- Added **eased 6-tick target transitions** with overshoot suppression.
- Added **improved sticky targeting** with unlock-range hysteresis.
- Added **natural cycle mode** with configurable cooldown.
- Added **public `getAimAngles()` API** for external modules.
- Reworked **GCD grid enforcement** to apply to every smoothed delta.
- Reworked **micro-noise** to multi-frequency, capped at ~`0.02°`.
- Added **Freedom Hitbox Roaming** (Head / Body / Feet / Roaming).
- Strict player-only targeting enforced.

### `0.9.x` — Pre-release
- Initial aim assist core: additive pull, ease-out damping, manual override.
- Basic closest-target selection.

---

## 🤝 Contributing

1. Fork the repository and create a branch:
   `git checkout -b feature/my-feature`
2. Follow the existing code style (Java 21, 4-space indent, no wildcard imports).
3. Keep changes focused — one feature or fix per pull request.
4. Test against **Grim** and **Vulcan** test servers before submitting rotation changes.
5. Open a PR describing the change, the motivation, and any config additions.

Please **do not** open PRs that add aggressive rotation snapping, silent-aim
behaviour, or anything that breaks the additive-pull design.

---

## 📄 License & Disclaimer

Licensed under the **GNU General Public License v3.0** — see [LICENSE](LICENSE).

```text
This program is free software: you can redistribute it and/or modify it under
the terms of the GNU General Public License as published by the Free Software
Foundation, either version 3 of the License, or (at your option) any later
version.
```

> [!WARNING]
> **Disclaimer:** This project is provided for **educational and research
> purposes only**. Using client modifications on multiplayer servers may violate
> their terms of service and can result in a ban. The authors accept **no
> liability** for account suspensions, bans, or any other consequences arising
> from the use of this software. You are solely responsible for how you use it.
