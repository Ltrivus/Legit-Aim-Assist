package com.advancedaimassist.utils;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

/**
 * A snapshot of a candidate target. It is rebuilt every tick because entities move.
 *
 * entity   the target entity
 * point    the current aim point used for filtering (before prediction)
 * distance distance from the player's eyes to {@code point}
 * angle in degrees between the current look direction and {@code point}
 * total health including absorption
 */
public record AimTarget(Entity entity, Vec3 point, double distance, double angle, float health) {
}
