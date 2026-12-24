package com.juniperdev.bygone.common.entity.animal;

import com.juniperdev.bygone.common.entity.ai.WhiskbillEatGourdGoal;
import com.juniperdev.bygone.core.init.JamiesModTag;
import com.juniperdev.bygone.core.registry.BGBlocks;
import com.juniperdev.bygone.core.registry.BGEntityTypes;
import com.juniperdev.bygone.core.registry.BGItems;
import com.juniperdev.bygone.core.registry.BGSoundEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class WhiskbillEntity extends Animal {
    private static final EntityDimensions BABY_BASE_DIMENSIONS;
    private static final EntityDataAccessor<Byte> DATA_FLAGS_ID;
    private static final int FLAG_CLIMBING = 1;
    private static final int FLAG_RESTING = 2;
    private static final EntityDataAccessor<Byte> DATA_GOURD_GLOW;
    private static final EntityDataAccessor<Long> DATA_GLOW_END;
    private static final EntityDataAccessor<Float> DATA_GLOW_START_STRENGTH;
    private static final int GLOW_DURATION = 2400;
    private static final int GLOW_FADE_IN = 40;
    private static final int GLOW_FADE_OUT = 400;

    static {
        BABY_BASE_DIMENSIONS = BGEntityTypes.WHISKBILL.get().getDimensions().withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F,
                BGEntityTypes.WHISKBILL.get().getHeight() + 0.125F, 0.0F)).scale(0.45F);
        DATA_FLAGS_ID = SynchedEntityData.defineId(WhiskbillEntity.class, EntityDataSerializers.BYTE);
        DATA_GOURD_GLOW = SynchedEntityData.defineId(WhiskbillEntity.class, EntityDataSerializers.BYTE);
        DATA_GLOW_END = SynchedEntityData.defineId(WhiskbillEntity.class, EntityDataSerializers.LONG);
        DATA_GLOW_START_STRENGTH = SynchedEntityData.defineId(WhiskbillEntity.class, EntityDataSerializers.FLOAT);
    }

    public AnimationState idleAnimationState = new AnimationState();
    public AnimationState walkAnimationState = new AnimationState();
    private float walkAnimationWeight;
    private float walkAnimationWeightO;
    private float restProgress;
    private float restProgressO;

    public WhiskbillEntity(EntityType<? extends WhiskbillEntity> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0.10F).add(Attributes.MAX_HEALTH, 10.0F);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_FLAGS_ID, (byte) 0);
        builder.define(DATA_GOURD_GLOW, (byte) GourdGlow.NONE.ordinal());
        builder.define(DATA_GLOW_END, 0L);
        builder.define(DATA_GLOW_START_STRENGTH, 0.0F);
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        if (this.entityData.get(DATA_GLOW_END) > this.level().getGameTime()) {
            compound.putByte("GourdGlow", this.entityData.get(DATA_GOURD_GLOW));
            compound.putLong("GourdGlowEnd", this.entityData.get(DATA_GLOW_END));
            compound.putFloat("GourdGlowStartStrength", this.entityData.get(DATA_GLOW_START_STRENGTH));
        }
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        byte glow = compound.getByte("GourdGlow");
        long end = compound.getLong("GourdGlowEnd");
        if (glow > 0 && glow < GourdGlow.VALUES.length && end > this.level().getGameTime()) {
            this.setGourdGlow(GourdGlow.VALUES[glow], end, Mth.clamp(compound.getFloat("GourdGlowStartStrength"), 0.0F, 1.0F));
        } else {
            this.setGourdGlow(GourdGlow.NONE, 0L, 0.0F);
        }
    }

    private void setupAnimationStates() {
        this.idleAnimationState.startIfStopped(this.tickCount);
        this.walkAnimationState.startIfStopped(this.tickCount);
        this.walkAnimationWeightO = this.walkAnimationWeight;
        this.walkAnimationWeight = Mth.approach(this.walkAnimationWeight, this.walkAnimation.speed() > 0.01F ? 1.0F : 0.0F, 0.1F);
        this.restProgressO = this.restProgress;
        boolean resting = this.isResting();
        this.restProgress = Mth.approach(this.restProgress, resting ? 1.0F : 0.0F, resting ? 0.025F : 0.08F);
    }

    public float getRestProgress(float partialTick) {
        return (float) Mth.smoothstep(Mth.lerp(partialTick, this.restProgressO, this.restProgress));
    }

    public boolean isResting() {
        return (this.entityData.get(DATA_FLAGS_ID) & FLAG_RESTING) != 0;
    }

    private void setWhiskbillFlag(int flag, boolean enabled) {
        byte flags = this.entityData.get(DATA_FLAGS_ID);
        this.entityData.set(DATA_FLAGS_ID, (byte) (enabled ? flags | flag : flags & ~flag));
    }

    public float getWalkAnimationWeight(float partialTick) {
        return Mth.lerp(partialTick, this.walkAnimationWeightO, this.walkAnimationWeight);
    }

    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(SoundEvents.SNIFFER_STEP, 0.15F, 1.0F);
    }

    public SoundEvent getEatingSound(ItemStack stack) {
        return SoundEvents.SNIFFER_EAT;
    }

    protected SoundEvent getAmbientSound() {
        return this.isResting() ? null : BGSoundEvents.WHISKBILL_AMBIENT_ADDITIONS_EVENT;
    }

    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return BGSoundEvents.WHISKBILL_HURT_ADDITIONS_EVENT;
    }

    protected SoundEvent getDeathSound() {
        return BGSoundEvents.WHISKBILL_DEATH_ADDITIONS_EVENT;
    }

    public boolean isClimbing() {
        return (this.entityData.get(DATA_FLAGS_ID) & FLAG_CLIMBING) != 0;
    }

    public void setClimbing(boolean climbing) {
        this.setWhiskbillFlag(FLAG_CLIMBING, climbing);
    }

    public boolean hurt(DamageSource source, float amount) {
        if (this.level().isClientSide) return false;
        if (source.is(DamageTypeTags.IS_PLAYER_ATTACK) && source.getDirectEntity() instanceof LivingEntity attacker) {
            attacker.hurt(this.damageSources().thorns(this), 2.0F);
            attacker.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0), this);
        }
        return super.hurt(source, amount);
    }

    public boolean onClimbable() {
        return this.isClimbing();
    }

    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.setupAnimationStates();
        } else {
            this.setClimbing(this.horizontalCollision);
        }
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(1, new ClimbOnTopOfPowderSnowGoal(this, this.level()));
        this.goalSelector.addGoal(2, new BreedGoal(this, 0.8));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.0F, this::isFood, false));
        this.goalSelector.addGoal(4, new AvoidEntityGoal<>(this, Player.class, 16.0F, 1.3, 1.4,
                player -> !this.isBaby() && !player.isDiscrete() && EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(player)));
        this.goalSelector.addGoal(4, new WhiskbillEatGourdGoal(this, 1.5, 11, 9));
        this.goalSelector.addGoal(6, new RestGoal());
        this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 0.6));
        this.goalSelector.addGoal(11, new LookAtPlayerGoal(this, Player.class, 10.0F));
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return stack.is(JamiesModTag.WHISKBILL_FOOD);
    }

    @Override
    protected void usePlayerItem(Player player, InteractionHand hand, ItemStack stack) {
        if (!this.level().isClientSide) this.setWhiskbillFlag(FLAG_RESTING, false);
        this.onGourdEaten(stack.getItem());
        super.usePlayerItem(player, hand, stack);
    }

    public void onGourdEaten(ItemLike food) {
        GourdGlow glow = GourdGlow.fromFood(food);
        if (!this.level().isClientSide && glow != GourdGlow.NONE) {
            this.setGourdGlow(glow, this.level().getGameTime() + GLOW_DURATION, this.getGourdGlowStrength(0.0F));
        }
    }

    private void setGourdGlow(GourdGlow glow, long end, float startStrength) {
        this.entityData.set(DATA_GOURD_GLOW, (byte) glow.ordinal());
        this.entityData.set(DATA_GLOW_END, end);
        this.entityData.set(DATA_GLOW_START_STRENGTH, startStrength);
    }

    public GourdGlow getGourdGlow() {
        if (this.entityData.get(DATA_GLOW_END) <= this.level().getGameTime()) return GourdGlow.NONE;
        return GourdGlow.VALUES[this.entityData.get(DATA_GOURD_GLOW)];
    }

    public float getGourdGlowStrength(float partialTicks) {
        float remaining = this.entityData.get(DATA_GLOW_END) - this.level().getGameTime() - partialTicks;
        if (remaining <= 0.0F) return 0.0F;
        if (remaining < GLOW_FADE_OUT) {
            return (float) Mth.smoothstep(remaining / GLOW_FADE_OUT);
        }
        float elapsed = GLOW_DURATION - remaining;
        if (elapsed >= GLOW_FADE_IN) return 1.0F;
        float fadeIn = (float) Mth.smoothstep(Math.max(0.0F, elapsed / GLOW_FADE_IN));
        return Mth.lerp(fadeIn, this.entityData.get(DATA_GLOW_START_STRENGTH), 1.0F);
    }

    public enum GourdGlow {
        NONE, BEIGE, MAUVE, VERDANT;

        private static final GourdGlow[] VALUES = values();

        public static GourdGlow fromFood(ItemLike food) {
            if (food == BGBlocks.GOURD_LANTERN_BEIGE.get() || food == BGItems.BEIGE_SLICE.get()) return BEIGE;
            if (food == BGBlocks.GOURD_LANTERN_MUAVE.get() || food == BGItems.MUAVE_SLICE.get()) return MAUVE;
            if (food == BGBlocks.GOURD_LANTERN_VERDANT.get() || food == BGItems.VERDANT_SLICE.get()) return VERDANT;
            return NONE;
        }

        public Item getSeeds() {
            return switch (this) {
                case BEIGE -> BGItems.BEIGE_GOURD_SEEDS.get();
                case MAUVE -> BGItems.MUAVE_GOURD_SEEDS.get();
                case VERDANT -> BGItems.VERDANT_GOURD_SEEDS.get();
                case NONE -> Items.AIR;
            };
        }
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return BGEntityTypes.WHISKBILL.get().create(serverLevel);
    }

    public boolean isSteppingCarefully() {
        return this.isCrouching() || super.isSteppingCarefully();
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        return this.isBaby() ? BABY_BASE_DIMENSIONS : super.getDefaultDimensions(pose);
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType reason) {
        return BGEntityTypes.canSpawnOnMossOrSand(level, this.blockPosition());
    }

    @Override
    public int getMaxSpawnClusterSize() {
        return 4;
    }

    private class RestGoal extends Goal {
        private int nextRest = random.nextInt(600, 1800);
        private int wakeUp;

        RestGoal() {
            this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP));
        }

        private boolean canRest() {
            return onGround() && !isInWaterOrBubble() && !isInLava() && !isOnFire() && !isClimbing()
                    && !isPassenger() && !isVehicle() && !isInLove() && hurtTime == 0
                    && getDeltaMovement().horizontalDistanceSqr() < 0.001;
        }

        @Override
        public boolean canUse() {
            return tickCount >= this.nextRest && getNavigation().isDone() && this.canRest();
        }

        @Override
        public boolean canContinueToUse() {
            return isResting() && tickCount < this.wakeUp && this.canRest();
        }

        @Override
        public void start() {
            getNavigation().stop();
            setWhiskbillFlag(FLAG_RESTING, true);
            this.wakeUp = tickCount + random.nextInt(300, 700);
        }

        @Override
        public void stop() {
            setWhiskbillFlag(FLAG_RESTING, false);
            this.nextRest = tickCount + random.nextInt(1200, 3000);
        }
    }
}
