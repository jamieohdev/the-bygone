package com.juniperdev.bygone.common.entity.ai;

import com.juniperdev.bygone.common.block.gourds.GourdLanternBlock;
import com.juniperdev.bygone.common.entity.animal.WhiskbillEntity;
import com.juniperdev.bygone.common.entity.animal.WhiskbillEntity.GourdGlow;
import com.juniperdev.bygone.core.registry.BGSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class WhiskbillEatGourdGoal extends MoveToBlockGoal {
    private final WhiskbillEntity whiskbill;
    private int eatingTicks;
    private int travelTicks;
    private int waitingTicks;

    public WhiskbillEatGourdGoal(WhiskbillEntity whiskbill, double speedModifier, int searchRange, int verticalSearchRange) {
        super(whiskbill, speedModifier, searchRange, verticalSearchRange);
        this.whiskbill = whiskbill;
    }

    @Override
    protected @NotNull BlockPos getMoveToTarget() {
        return this.blockPos;
    }

    @Override
    public double acceptedDistance() {
        return 4.0;
    }

    @Override
    public boolean canUse() {
        if (!this.whiskbill.level().getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING)) return false;
        if (this.nextStartTick > 0) {
            --this.nextStartTick;
            return false;
        }
        boolean found = this.findNearestBlock();
        this.nextStartTick = found ? reducedTickDelay(3600) : this.nextStartTick(this.whiskbill);
        return found;
    }

    @Override
    protected boolean isValidTarget(LevelReader level, BlockPos pos) {
        return level.hasChunkAt(pos) && isRipeGourd(level.getBlockState(pos));
    }

    private static boolean isRipeGourd(BlockState state) {
        return state.getBlock() instanceof GourdLanternBlock gourd && gourd.isFullyGrown(state)
                && GourdGlow.fromFood(gourd) != GourdGlow.NONE;
    }

    @Override
    public void start() {
        super.start();
        this.eatingTicks = 0;
        this.travelTicks = 0;
        this.waitingTicks = 0;
    }

    @Override
    public void stop() {
        super.stop();
        this.whiskbill.fallDistance = 1.0F;
    }

    @Override
    public void tick() {
        super.tick();
        if (!(this.whiskbill.level() instanceof ServerLevel level)) return;

        BlockPos pos = this.whiskbill.blockPosition();
        if (this.blockPos.distToCenterSqr(pos.getX(), pos.getY(), pos.getZ()) < 8.2F) {
            this.whiskbill.getNavigation().stop();
        }
        if (this.isReachedTarget()) {
            this.eatGourd(level);
        } else if (this.travelTicks > 220 || this.blockPos.getY() > pos.getY() + 1
                && Math.abs(this.blockPos.getX() - pos.getX()) < 4 && Math.abs(this.blockPos.getZ() - pos.getZ()) < 4) {
            if (this.waitingTicks++ > 65 && this.isValidTarget(level, this.blockPos)) {
                this.knockGourdDown(level, pos);
            }
        }
        ++this.travelTicks;
    }

    private void eatGourd(ServerLevel level) {
        BlockState state = level.getBlockState(this.blockPos);
        if (!isRipeGourd(state)) return;

        Vec3 center = this.blockPos.getCenter();
        this.whiskbill.getLookControl().setLookAt(center);
        Vec3 movement = this.whiskbill.getDeltaMovement();
        this.whiskbill.setDeltaMovement(movement.x, this.eatingTicks % 2 == 0 ? -0.3 : 0.3, movement.z);
        RandomSource random = this.whiskbill.getRandom();
        if (this.eatingTicks > 0) {
            level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(state.getBlock())),
                    center.x, center.y + 0.2, center.z, 3, (random.nextFloat() - 0.5) * 0.08,
                    (random.nextFloat() - 0.5) * 0.08, (random.nextFloat() - 0.5) * 0.08, 0.15F);
        }
        if (this.eatingTicks % 6 == 0) {
            level.playSound(null, this.blockPos, SoundEvents.CAMEL_EAT, SoundSource.HOSTILE, 0.5F, 0.9F + random.nextFloat() * 0.2F);
        }
        if (this.eatingTicks++ > 60 && level.removeBlock(this.blockPos, false)) {
            this.whiskbill.onGourdEaten(state.getBlock());
            this.whiskbill.spawnAtLocation(this.whiskbill.getGourdGlow().getSeeds());
            level.sendParticles(ParticleTypes.POOF, center.x, this.blockPos.getY(), center.z, 20, 0.02, 0.02, 0.02, 0.15F);
            level.playSound(null, this.blockPos, SoundEvents.PLAYER_BURP, SoundSource.BLOCKS, 0.7F, 0.9F + level.random.nextFloat() * 0.2F);
        }
    }

    private void knockGourdDown(ServerLevel level, BlockPos pos) {
        Vec3 start = this.whiskbill.getEyePosition();
        Vec3 offset = this.blockPos.getCenter().subtract(start);
        Vec3 direction = offset.normalize();
        int distance = Mth.floor(offset.length());
        for (int i = 1; i < distance; i++) {
            Vec3 point = start.add(direction.scale(i));
            level.sendParticles(ParticleTypes.SMALL_GUST, point.x, point.y, point.z, 4, 0.02, 0.02, 0.02, 0.15);
        }
        level.playSound(this.whiskbill, pos, BGSoundEvents.WHISKBILL_ROAR_ADDITIONS_EVENT, SoundSource.HOSTILE, 0.9F, 1.5F);
        level.playSound(this.whiskbill, pos, BGSoundEvents.WHISKBILL_ROAR_ADDITIONS_EVENT, SoundSource.HOSTILE, 0.05F, 1.0F);
        FallingBlockEntity.fall(level, this.blockPos, level.getBlockState(this.blockPos));
        this.nextStartTick = reducedTickDelay(60);
        this.stop();
    }
}
