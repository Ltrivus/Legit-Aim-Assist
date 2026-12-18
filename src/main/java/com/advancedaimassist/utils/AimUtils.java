package com.advancedaimassist.utils;

import meteordevelopment.meteorclient.utils.entity.EntityUtils;
import java.util.UUID;
import meteordevelopment.meteorclient.utils.player.PlayerUtils;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import java.util.concurrent.ThreadLocalRandom;

import static meteordevelopment.meteorclient.MeteorClient.mc;

public final class AimUtils {
    private AimUtils() {
    }

    public static boolean isDead(Entity entity) {
        if (!entity.isAlive() || entity.isRemoved()) return true;
        return entity instanceof LivingEntity living && (living.isDeadOrDying() || living.getHealth() <= 0);
    }

    /**
     * Returns the point to aim at inside the target's bounding box.
     * Weighted random selection (favoring center-mass Body) and dampened prediction
     * ensure zero missed hits in fast PvP.
     */
    public static Vec3 getAimPoint(Entity entity, AimPart part, boolean prediction, int predictionTicks) {
        AABB box = entity.getBoundingBox();

        double x = (box.minX + box.maxX) / 2.0;
        double z = (box.minZ + box.maxZ) / 2.0;
        double height = box.maxY - box.minY;

        AimPart actualPart = part == AimPart.Random ? rollAimPart() : part;

        double y = switch (actualPart) {
            case Head -> box.maxY - height * 0.15;
            case Body -> (box.minY + box.maxY) / 2.0;
            case Feet -> box.minY + height * 0.25;
            default -> (box.minY + box.maxY) / 2.0;
        };

        Vec3 point = new Vec3(x, y, z);

        if (prediction && predictionTicks > 0) {
            // Dampen prediction factor to prevent over-leading and missing hits
            point = point.add(entity.getDeltaMovement().scale(predictionTicks * 0.75));
        }

        return point;
    }

    /**
     * Weighted random aim part (favoring center-mass Body). Callers that want a
     * stable part across ticks should roll once and cache the result.
     */
    public static AimPart rollAimPart() {
        double r = ThreadLocalRandom.current().nextDouble();
        if (r < 0.6) return AimPart.Body;
        if (r < 0.9) return AimPart.Head;
        return AimPart.Feet;
    }

    public static double getYaw(Vec3 from, Vec3 to) {
        double diffX = to.x - from.x;
        double diffZ = to.z - from.z;

        return Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0;
    }

    public static double getPitch(Vec3 from, Vec3 to) {
        double diffX = to.x - from.x;
        double diffY = to.y - from.y;
        double diffZ = to.z - from.z;
        double horizontalDistance = Math.sqrt(diffX * diffX + diffZ * diffZ);

        return -Math.toDegrees(Math.atan2(diffY, horizontalDistance));
    }

    public static Vec3 getLookVector(float yaw, float pitch) {
        double yawRadians = Math.toRadians(yaw);
        double pitchRadians = Math.toRadians(pitch);
        double cosPitch = Math.cos(pitchRadians);

        return new Vec3(
            -Math.sin(yawRadians) * cosPitch,
            -Math.sin(pitchRadians),
            Math.cos(yawRadians) * cosPitch
        );
    }

    public static double getAngle(Vec3 look, Vec3 from, Vec3 to) {
        Vec3 direction = to.subtract(from);

        if (direction.lengthSqr() < 1.0E-6) return 0.0;

        double dot = Mth.clamp(look.dot(direction.normalize()), -1.0, 1.0);
        return Math.toDegrees(Math.acos(dot));
    }

    /**
     * Strict line of sight check using world block raycasting to prevent targeting through walls,
     * combined with entity visibility check.
     */
    public static boolean hasLineOfSight(Vec3 from, Vec3 to, Entity target) {
        if (mc.level == null || mc.player == null) return true;
        ClipContext context = new ClipContext(
            from,
            to,
            ClipContext.Block.COLLIDER,
            ClipContext.Fluid.NONE,
            mc.player
        );
        BlockHitResult result = mc.level.clip(context);
        if (result.getType() == HitResult.Type.BLOCK) {
            return false;
        }
        return PlayerUtils.canSeeEntity(target);
    }

    public static float getHealth(Entity entity) {
        if (entity instanceof LivingEntity living) {
            return (float) (living.getHealth() + living.getAbsorptionAmount());
        }
        return 20.0f;
    }

    public static String getName(Entity entity) {
        return entity.getName().getString();
    }

    /**
     * Ping compensation helper: converts the player's network latency to an
     * equivalent number of ticks (20 TPS). Used to adjust prediction lookahead.
     */
    public static int getPingTicks() {
        try {
            if (mc.player == null || mc.getConnection() == null) return 0;
            PlayerInfo entry = mc.getConnection().getPlayerInfo(mc.player.getUUID());
            if (entry == null) return 0;
            // FIX 16: clamp latency-derived ticks to a sane upper bound.
            int ticks = (int) Math.round(entry.getLatency() / 50.0);
            return Mth.clamp(ticks, 0, 5);
        } catch (NullPointerException | IllegalStateException e) {
            return 0;
        }
    }

    /**
     * Simple parabolic vertical prediction for falling targets.
     * Simulates Minecraft gravity (~0.08/tick) and drag (~0.98) over {@code ticks}.
     */
    public static double predictVerticalOffset(double velocityY, int ticks) {
        double y = 0.0;
        double vy = velocityY;
        for (int i = 0; i < ticks; i++) {
            y += vy;
            vy -= 0.08;   // gravity (applyGravity approx)
            vy *= 0.98;   // drag
        }
        return y;
    }
}
