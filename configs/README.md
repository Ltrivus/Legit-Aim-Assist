# Configuration presets

Each `.txt` file holds one code for Meteor's own config import.

| Preset | Use it for |
| --- | --- |
| [`practice.txt`](practice.txt) | Singleplayer and private test worlds. Fast, steady, no need to hold left-click |
| [`soft-assist.txt`](soft-assist.txt) | A light pull that is easy to override with the mouse |
| [`duel-1v1.txt`](duel-1v1.txt) | One opponent at close range |
| [`team-fight.txt`](team-fight.txt) | Several opponents, lowest health first |
| [`pve-mobs.txt`](pve-mobs.txt) | Common hostile mobs only, players ignored |
| [`high-ping.txt`](high-ping.txt) | High-latency connections |

## Importing

1. Open the preset and copy its whole content.
2. In game, open the Meteor GUI (`Right Shift`), then **Combat**, and right-click **Advanced Aim Assist**.
3. Press the paste button at the bottom of the window, or `Ctrl+V`.

> [!WARNING]
> Importing resets every setting of this module to its default, then applies the
> preset. To keep your current setup, press the copy button first and save the code.

The keybind and the on/off state are not changed. Settings missing from the
tables below use their default value, listed in the [main README](../README.md).

These values are starting points derived from how the code works. They have not
been tuned on live servers, and none of them makes the module safe to use where
it is not allowed.

## `practice.txt`

| Setting | Value |
| --- | --- |
| `only-when-clicking` | `false` |
| `range` | `4.5` |
| `horizontal-speed` | `300` |
| `vertical-speed` | `180` |
| `fov` | `180` |
| `smoothness` | `0.2` |
| `jitter-intensity` | `0` |
| `realistic-timing` | `false` |

## `soft-assist.txt`

| Setting | Value |
| --- | --- |
| `range` | `3.5` |
| `horizontal-speed` | `80` |
| `vertical-speed` | `50` |
| `fov` | `60` |
| `smoothness` | `0.7` |
| `escape-angle` | `40` |
| `hitbox-target` | `Body` |

## `duel-1v1.txt`

Multi-target is off, so `priority` decides the target: the one nearest the crosshair.

| Setting | Value |
| --- | --- |
| `range` | `3.5` |
| `horizontal-speed` | `140` |
| `fov` | `90` |
| `hitbox-target` | `Body` |
| `unlock-range` | `4.5` |
| `multi-target` | `false` |
| `priority` | `Angle` |

## `team-fight.txt`

`sticky-target` stays on, so the lowest-health rule applies when a new target is
picked, not in the middle of a lock.

| Setting | Value |
| --- | --- |
| `horizontal-speed` | `200` |
| `vertical-speed` | `110` |
| `fov` | `160` |
| `multi-target` | `true` |
| `multi-target-mode` | `LowestHealth` |
| `switch-cooldown` | `10` |

## `pve-mobs.txt`

| Setting | Value |
| --- | --- |
| `range` | `4.5` |
| `horizontal-speed` | `220` |
| `vertical-speed` | `140` |
| `fov` | `180` |
| `realistic-timing` | `false` |
| `hitbox-target` | `Body` |
| `entities` | zombie, husk, drowned, zombie_villager, skeleton, stray, bogged, spider, cave_spider, creeper, witch, slime, pillager, vindicator |

## `high-ping.txt`

The module already adds your latency to `prediction-ticks`, up to 5 ticks in
total, so the base value is kept low to avoid aiming too far ahead.

| Setting | Value |
| --- | --- |
| `prediction-ticks` | `1` |
| `smoothness` | `0.5` |
| `jitter-intensity` | `0.5` |
| `hitbox-target` | `Body` |
