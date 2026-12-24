package com.juniperdev.bygone.common.item;

import com.juniperdev.bygone.core.registry.BGParticleTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class BaitwormWaterEffect {
    private static final Map<ServerLevel, Map<BlockPos, EffectData>> ACTIVE_EFFECTS = new HashMap<>();

    public static void addEffect(ServerLevel level, BlockPos pos, int radius, int duration) {
        ACTIVE_EFFECTS.computeIfAbsent(level, k -> new HashMap<>())
                .put(pos.immutable(), new EffectData(radius, level.getGameTime() + duration));

        for (BlockPos block : BlockPos.betweenClosed(pos.offset(-radius, -radius, -radius), pos.offset(radius, radius, radius))) {
            if (level.isWaterAt(block) && level.random.nextFloat() < 0.3F) {
                level.sendParticles(ParticleTypes.FISHING, block.getX() + 0.5, block.getY() + 0.5, block.getZ() + 0.5, 1,
                        level.random.nextDouble() * 0.5 - 0.25, level.random.nextDouble() * 0.5 - 0.25,
                        level.random.nextDouble() * 0.5 - 0.25, 0.1);
            }
        }
    }

    public static Set<BlockPos> getNearbyBait(ServerLevel level, BlockPos pos, int range) {
        Map<BlockPos, EffectData> levelEffects = ACTIVE_EFFECTS.get(level);
        if (levelEffects == null) return Set.of();

        Set<BlockPos> nearby = new HashSet<>();
        for (Map.Entry<BlockPos, EffectData> entry : levelEffects.entrySet()) {
            BlockPos center = entry.getKey();
            if (pos.distSqr(center) <= range * range && entry.getValue().isActive(level, center)) {
                nearby.add(center);
            }
        }
        return nearby;
    }

    public static boolean isBaitActive(ServerLevel level, BlockPos center) {
        Map<BlockPos, EffectData> levelEffects = ACTIVE_EFFECTS.get(level);
        EffectData data = levelEffects == null ? null : levelEffects.get(center);
        return data != null && data.isActive(level, center);
    }

    public static boolean isInBaitwormWater(ServerLevel level, BlockPos pos) {
        Map<BlockPos, EffectData> levelEffects = ACTIVE_EFFECTS.get(level);
        if (levelEffects == null || !level.isWaterAt(pos)) return false;

        for (Map.Entry<BlockPos, EffectData> entry : levelEffects.entrySet()) {
            EffectData data = entry.getValue();
            if (level.getGameTime() < data.expiresAt && pos.distSqr(entry.getKey()) <= data.radius * data.radius) return true;
        }
        return false;
    }

    public static void tick(ServerLevel level) {
        Map<BlockPos, EffectData> levelEffects = ACTIVE_EFFECTS.get(level);
        if (levelEffects == null) return;

        long currentTime = level.getGameTime();
        Iterator<Map.Entry<BlockPos, EffectData>> iterator = levelEffects.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<BlockPos, EffectData> entry = iterator.next();
            BlockPos centerPos = entry.getKey();
            EffectData data = entry.getValue();

            if (currentTime >= data.expiresAt) {
                iterator.remove();
            } else if (currentTime % 5 == 0) {
                spawnParticles(level, centerPos, data.radius);
            }
        }

        if (levelEffects.isEmpty()) {
            ACTIVE_EFFECTS.remove(level);
        }
    }

    private static void spawnParticles(ServerLevel level, BlockPos centerPos, int radius) {
        for (int i = 0; i < 3; i++) {
            int x = level.random.nextInt(radius * 2 + 1) - radius;
            int z = level.random.nextInt(radius * 2 + 1) - radius;

            BlockPos surfacePos = centerPos.offset(x, 0, z);

            if (level.isWaterAt(surfacePos) && !level.isWaterAt(surfacePos.above())) {
                level.sendParticles(BGParticleTypes.WORM, surfacePos.getX() + 0.5, surfacePos.getY() + 0.5, surfacePos.getZ() + 0.5,
                        2, level.random.nextDouble() * 0.3 - 0.15, 0.05, level.random.nextDouble() * 0.3 - 0.15, 0.05);
            }
        }
    }

    private record EffectData(int radius, long expiresAt) {
        boolean isActive(ServerLevel level, BlockPos pos) {
            return level.getGameTime() < this.expiresAt && level.hasChunkAt(pos) && level.isWaterAt(pos);
        }
    }
}
