# RetroKnockback

RetroKnockback changes mob knockback to feel closer to old Minecraft beta-style combat.

The mod focuses on simple, configurable knockback behavior for mobs, with a beta-style vertical response and adjustable values for forward and upward motion.

## Features

- Beta-style mob knockback simulation
- Configurable forward knockback
- Configurable upward knockback
- Configurable beta simulation sine multiplier
- Optional debug commands for testing values in-game

## Config

RetroKnockback uses the NeoForge config system.

Default values:

- `beta_simulate=true`
- `forward=0.0`
- `sin_multiplier=0.5`
- `upward=0.3`
- `debug_commands=true`

## Debug commands

When `debug_commands` is enabled:

- `/retroknockback show`
- `/retroknockback set forward <value>`
- `/retroknockback set upward <value>`
- `/retroknockback set sin_multiplier <value>`
- `/retroknockback set beta_simulate <true|false>`

Short alias:

- `/rk`

## Notes

This mod is designed around the feel of retro knockback, not exact vanilla modern behavior.

It mainly targets mobs and is intended to make hits feel more immediate and old-school.
