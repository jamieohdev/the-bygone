package com.juniperdev.bygone.common.entity.animal;

import com.juniperdev.bygone.common.item.CustomAnimalArmorItem;
import com.juniperdev.bygone.common.block.BigBeakEggBlock;
import com.juniperdev.bygone.core.init.JamiesModTag;
import com.juniperdev.bygone.core.registry.BGBlocks;
import com.juniperdev.bygone.core.registry.BGEntityTypes;
import com.juniperdev.bygone.core.registry.BGSoundEvents;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Rabbit;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Markings;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.world.level.*;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.ticks.ContainerSingleItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.IntUnaryOperator;

public class BigBeakEntity extends AbstractHorse implements VariantHolder<BigBeakVariants> {
    private static final EntityDataAccessor<Integer> DATA_ID_TYPE_VARIANT;
    private static final float MIN_HEALTH_BONUS = generateMaxHealth(max -> 0);
    private static final float MAX_HEALTH_BONUS = generateMaxHealth(max -> max);
    private static final EntityDimensions BABY_BASE_DIMENSIONS;

    static {
        DATA_ID_TYPE_VARIANT = SynchedEntityData.defineId(BigBeakEntity.class, EntityDataSerializers.INT);
        BABY_BASE_DIMENSIONS = BGEntityTypes.BIG_BEAK.get().getDimensions().withAttachments(EntityAttachments.builder()
                .attach(EntityAttachment.PASSENGER, 0.0F, BGEntityTypes.BIG_BEAK.get().getHeight() + 0.125F, 0.0F)).scale(0.5F);
    }

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState walkingAnimationState = new AnimationState();
    public final AnimationState dancingAnimationState = new AnimationState();
    public final AnimationState flappingAnimationState = new AnimationState();
    private final Container inventory = new ContainerSingleItem() {
        @Override
        public ItemStack getTheItem() {
            return BigBeakEntity.this.getBodyArmorItem();
        }

        @Override
        public void setTheItem(ItemStack stack) {
            BigBeakEntity.this.setBodyArmorItem(stack);
        }

        @Override
        public void setChanged() {
        }

        @Override
        public boolean stillValid(Player player) {
            return player.getVehicle() == BigBeakEntity.this || player.canInteractWithEntity(
                    BigBeakEntity.this, 4.0);
        }
    };
    public int walkingAnimationTimeout = 0;
    public int flappingAnimationTimeout = 0;
    public float flapProgress;
    public float maxWingDeviation;
    public float prevMaxWingDeviation;
    public float prevFlapProgress;
    public float flapSpeed = 1.0F;
    Rabbit ref;
    private int idleAnimationTimeout = 0;
    private float field_28639 = 1.0F;

    public BigBeakEntity(EntityType<? extends BigBeakEntity> entityType, Level world) {
        super(entityType, world);
    }

    public static AttributeSupplier.Builder createBigBeakAttributes() {
        return Mob.createMobAttributes().add(Attributes.JUMP_STRENGTH, 2.0)
                .add(Attributes.MAX_HEALTH, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.4)
                .add(Attributes.STEP_HEIGHT, 2.0)
                .add(Attributes.SAFE_FALL_DISTANCE, 100.0)
                .add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.5);
    }

    protected static float generateMaxHealth(IntUnaryOperator randomIntGetter) {
        return 1.0F + (float) randomIntGetter.applyAsInt(2) + (float) randomIntGetter.applyAsInt(3);
    }

    static double createOffspringAttribute(double parentBase, double otherParentBase, double min, double max, @NotNull RandomSource random) {
        if (max <= min) {
            throw new IllegalArgumentException("Incorrect range for an attribute");
        } else {
            parentBase = Mth.clamp(parentBase, min, max);
            otherParentBase = Mth.clamp(otherParentBase, min, max);
            double d = 0.15 * (max - min);
            double e = Math.abs(parentBase - otherParentBase) + d * 2.0;
            double f = (parentBase + otherParentBase) / 2.0;
            double g = (random.nextDouble() + random.nextDouble() + random.nextDouble()) / 3.0 - 0.5;
            double h = f + e * g;
            double i;
            if (h > max) {
                i = h - max;
                return max - i;
            } else if (h < min) {
                i = min - h;
                return min + i;
            } else {
                return h;
            }
        }
    }

    protected static boolean isBrightEnoughToSpawn(BlockAndTintGetter world, BlockPos pos) {
        return world.getRawBrightness(pos, 0) > 1;
    }

    private static BigBeakVariants getRandomBigBeakVariant(LevelAccessor level, BlockPos pos) {
        Holder<Biome> holder = level.getBiome(pos);
        int i = level.getRandom().nextInt(100);
        if (holder.is(JamiesModTag.SPAWNS_WARM_BIGBEAKS)) {
            return i < 80 ? BigBeakVariants.SAVANNA : (i < 90 ? BigBeakVariants.NOMAD : BigBeakVariants.PEACHY);
        } else {
            return
                    i < 10 ? BigBeakVariants.PEACHY :
                    i < 11 ? BigBeakVariants.SAVANNA :
                    i < 12 ? BigBeakVariants.NOMAD:
                    i < 13 ? BigBeakVariants.FROSTY :
                    i < 14 ? BigBeakVariants.TROPICAL :
                    i < 15 ? BigBeakVariants.BLUEBILL :
                    i < 40 ? BigBeakVariants.FABLEGENDER :
                    i < 41 ? BigBeakVariants.LESBIAN :
                    i < 42 ? BigBeakVariants.MLM :
                    i < 43 ? BigBeakVariants.TRANS :
                    i < 44 ? BigBeakVariants.NB:
                    i < 45 ? BigBeakVariants.BI :
                    i < 46 ? BigBeakVariants.PRIDE :
                    (i < 50 ? BigBeakVariants.PRIDE
                            : BigBeakVariants.NORMAL);
        }
    }

    public static boolean canSpawn(
            EntityType<? extends Mob> moobloomEntityType,
            LevelAccessor serverWorldAccess,
            MobSpawnType spawnReason,
            BlockPos blockPos,
            RandomSource random
    ) {
        return serverWorldAccess.getBlockState(blockPos.below()).is(Blocks.MOSS_BLOCK)
                || serverWorldAccess.getBlockState(blockPos).is(Blocks.MOSS_CARPET)
                || serverWorldAccess.getBlockState(blockPos).is(BGBlocks.AMBER_SAND.get())
                || serverWorldAccess.getBlockState(blockPos).is(BGBlocks.AMBER_SANDSTONE.get())
                || serverWorldAccess.getBlockState(blockPos.below()).is(BGBlocks.MOSSY_CLAYSTONE.get());
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_ID_TYPE_VARIANT, 0);
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Variant", this.getTypeVariant());
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.setTypeVariant(compound.getInt("Variant"));
    }

    private int getTypeVariant() {
        return this.entityData.get(DATA_ID_TYPE_VARIANT);
    }

    private void setTypeVariant(int typeVariant) {
        this.entityData.set(DATA_ID_TYPE_VARIANT, typeVariant);
    }

    private void setVariantAndMarkings(BigBeakVariants variant, Markings marking) {
        this.setTypeVariant(variant.getId() & 255 | marking.getId() << 8 & '\uff00');
    }

    public BigBeakVariants getVariant() {
        return BigBeakVariants.byId(this.getTypeVariant() & 255);
    }

    public void setVariant(BigBeakVariants variant) {
        this.setTypeVariant(variant.getId() & 255 | this.getTypeVariant() & -256);
    }

    public Markings getMarkings() {
        return Markings.byId((this.getTypeVariant() & '\uff00') >> 8);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.2));
        this.goalSelector.addGoal(1, new RunAroundLikeCrazyGoal(this, 1.2));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0, BigBeakEntity.class));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.0));
        this.goalSelector.addGoal(4, new TemptGoal(this, 1.2, this::isFood, false));
        this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.7));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        if (this.canPerformRearing()) {
            this.goalSelector.addGoal(9, new RandomStandGoal(this));
        }

        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, PestEntity.class, true));

        this.addBehaviourGoals();
    }

    @Override
    public void aiStep() {
        this.prevFlapProgress = this.flapProgress;
        this.prevMaxWingDeviation = this.maxWingDeviation;
        this.maxWingDeviation += (this.onGround() ? -1.0F : 4.0F) * 0.3F;
        this.maxWingDeviation = Mth.clamp(this.maxWingDeviation, 0.0F, 1.0F);
        if (!this.onGround() && this.flapSpeed < 1.0F) {
            this.flapSpeed = 1.0F;
            this.flappingAnimationTimeout = this.random.nextInt(100) + 100;
            this.flappingAnimationState.start(this.tickCount);
        } else {
            --this.flappingAnimationTimeout;
        }

        this.flapSpeed *= 0.9F;
        Vec3 vec3d = this.getDeltaMovement();
        if (!this.onGround() && vec3d.y < 0.0) {
            this.setDeltaMovement(vec3d.multiply(1.0, 0.6, 1.0));
        }

        this.flapProgress += this.flapSpeed * 2.0F;

        super.aiStep();
        if (!this.level().isClientSide && this.isAlive()) {
            if (this.random.nextInt(900) == 0 && this.deathTime == 0) {
                this.heal(1.0F);
            }

            if (this.canEatGrass()) {
                if (!this.isEating() && !this.isVehicle() && this.random.nextInt(300) == 0 && this.level().getBlockState(this.blockPosition().below()).is(Blocks.GRASS_BLOCK)) {
                    this.setEating(true);
                }
            }

            this.followMommy();
        }
    }

    @Override
    public float getLightLevelDependentMagicValue() {
        return 1.0F;
    }

    @Override
    protected boolean isFlapping() {
        return this.flyDist > this.field_28639;
    }

    @Override
    protected void onFlap() {
        this.field_28639 = this.flyDist + this.maxWingDeviation / 2.0F;
    }

    @Override
    public void containerChanged(Container sender) {
        ItemStack itemStack = this.getBodyArmorItem();
        super.containerChanged(sender);
        ItemStack itemStack2 = this.getBodyArmorItem();
        if (this.tickCount > 20 && this.isBodyArmorItem(itemStack2) && itemStack != itemStack2) {
            this.playSound(SoundEvents.HORSE_ARMOR, 0.5F, 1.0F);
        }

    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            setupAnimationStates();
        }
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        if (!state.liquid()) {
            BlockState blockState = this.level().getBlockState(pos.above());
            SoundType blockSoundGroup = state.getSoundType();
            if (blockState.is(Blocks.SNOW)) {
                blockSoundGroup = blockState.getSoundType();
            }

            if (this.isVehicle() && this.canGallop) {
                ++this.gallopSoundCounter;
                if (this.gallopSoundCounter > 5 && this.gallopSoundCounter % 3 == 0) {
                    this.playGallopSound(blockSoundGroup);
                } else if (this.gallopSoundCounter <= 5) {
                    this.playSound(BGSoundEvents.BIGBEAK_STEP_WOOD_ADDITIONS_EVENT, blockSoundGroup.getVolume() * 0.15F, blockSoundGroup.getPitch());
                }
            } else if (this.isWoodSoundType(blockSoundGroup)) {
                this.playSound(BGSoundEvents.BIGBEAK_STEP_WOOD_ADDITIONS_EVENT, blockSoundGroup.getVolume() * 0.15F, blockSoundGroup.getPitch());
            } else {
                this.playSound(BGSoundEvents.BIGBEAK_STEP_ADDITIONS_EVENT, blockSoundGroup.getVolume() * 0.15F, blockSoundGroup.getPitch());
            }

        }
    }

    @Override
    protected void playGallopSound(SoundType group) {
        this.playSound(BGSoundEvents.BIGBEAK_GALLOP_ADDITIONS_EVENT, group.getVolume() * 0.15F, group.getPitch());
    }

    private boolean isWoodSoundType(SoundType soundGroup) {
        return soundGroup == SoundType.WOOD || soundGroup == SoundType.NETHER_WOOD || soundGroup == SoundType.STEM || soundGroup == SoundType.CHERRY_WOOD || soundGroup == SoundType.BAMBOO_WOOD;
    }

    @Override
    public boolean removeWhenFarAway(double distanceSquared) {
        return this.isPassenger();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return BGSoundEvents.BIGBEAK_AMBIENT_ADDITIONS_EVENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return BGSoundEvents.BIGBEAK_DEATH_ADDITIONS_EVENT;
    }

    @Override
    @Nullable
    protected SoundEvent getEatingSound() {
        return BGSoundEvents.BIGBEAK_EAT_ADDITIONS_EVENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return BGSoundEvents.BIGBEAK_HURT_ADDITIONS_EVENT;
    }

    @Override
    protected void playJumpSound() {
        this.playSound(BGSoundEvents.BIGBEAK_JUMP_ADDITIONS_EVENT, 0.4F, 1.0F);
    }

    @Override
    public boolean canJump() {
        return this.onGround() && super.canJump();
    }

    @Override
    public void onPlayerJump(int jumpPower) {
        if (!this.canJump()) {
            this.playerJumpPendingScale = 0.0F;
            return;
        }

        super.onPlayerJump(jumpPower);
    }

    @Override
    public void handleStartJump(int jumpPower) {
        if (!this.canJump()) {
            return;
        }

        super.handleStartJump(jumpPower);
    }

    @Override
    protected void executeRidersJump(float jumpScale, Vec3 travelVector) {
        if (!this.onGround() || this.isJumping()) {
            return;
        }

        super.executeRidersJump(jumpScale, travelVector);
        this.setOnGround(false);
    }

    private void eating() {
        if (!this.isSilent()) {
            SoundEvent soundevent = this.getEatingSound();
            if (soundevent != null) {
                this.level()
                        .playSound(
                                null,
                                this.getX(),
                                this.getY(),
                                this.getZ(),
                                soundevent,
                                this.getSoundSource(),
                                1.0F,
                                1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F
                        );
            }
        }
    }

    @Override
    protected boolean handleEating(Player player, ItemStack itemStack) {
        if (this.level().isClientSide) {
            return this.isFood(itemStack);
        }

        boolean ateFood = false;
        float healAmount = 0.0F;
        int growthSeconds = 0;
        int temperIncrease = 0;
        if (itemStack.is(JamiesModTag.BIGBEAK_BREEDING_FOOD)) {
            healAmount = 4.0F;
            growthSeconds = 60;
            temperIncrease = 5;
            if (this.isTamed() && this.getAge() == 0 && this.canFallInLove()) {
                ateFood = true;
                this.setInLove(player);
            }
        } else if (itemStack.is(JamiesModTag.BIGBEAK_FOOD)) {
            healAmount = 2.0F;
            growthSeconds = 30;
            temperIncrease = 3;
        }

        if (this.getHealth() < this.getMaxHealth() && healAmount > 0.0F) {
            this.heal(healAmount);
            ateFood = true;
        }

        if (this.isBaby() && growthSeconds > 0) {
            if (this.level() instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                        this.getRandomX(1.0), this.getRandomY() + 0.5, this.getRandomZ(1.0), 1, 0.0, 0.0, 0.0, 0.0);
            }
            this.ageUp(growthSeconds);
            ateFood = true;
        }

        if (temperIncrease > 0 && (ateFood || !this.isTamed()) && this.getTemper() < this.getMaxTemper()) {
            this.modifyTemper(temperIncrease);
            ateFood = true;
        }

        if (ateFood) {
            this.eating();
            this.gameEvent(GameEvent.EAT);
        }

        return ateFood;
    }

    public InteractionResult interactBigBeak(Player player, ItemStack itemStack) {
        if (this.level().isClientSide) {
            return InteractionResult.CONSUME;
        }

        boolean ateFood = this.handleEating(player, itemStack);
        if (ateFood) {
            itemStack.consume(1, player);
        }

        return ateFood ? InteractionResult.SUCCESS : InteractionResult.PASS;
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(JamiesModTag.BIGBEAK_FOOD) || itemStack.is(JamiesModTag.BIGBEAK_BREEDING_FOOD);
    }

    @Override
    public @NotNull InteractionResult mobInteract(Player player, InteractionHand interactionHand) {
        boolean canOpenInventory = !this.isBaby() && this.isTamed() && player.isSecondaryUseActive();
        if (!this.isVehicle() && !canOpenInventory) {
            ItemStack itemStack = player.getItemInHand(interactionHand);
            if (!itemStack.isEmpty()) {
                if (this.isFood(itemStack)) {
                    return this.interactBigBeak(player, itemStack);
                }

                if (!this.isTamed()) {
                    this.makeMad();
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }

                if (this.canUseSlot(EquipmentSlot.BODY) && this.isBodyArmorItem(itemStack) && !this.isWearingBodyArmor()) {
                    this.equipBigBeakArmor(player, itemStack);
                    return InteractionResult.sidedSuccess(this.level().isClientSide);
                }
            }
        }
        return super.mobInteract(player, interactionHand);
    }

    public void equipBigBeakArmor(Player player, ItemStack stack) {
        if (this.isBodyArmorItem(stack)) {
            this.setBodyArmorItem(stack.copyWithCount(1));
            stack.consume(1, player);
        }

    }

    @Override
    public boolean canMate(@NotNull Animal otherAnimal) {
        return otherAnimal != this && otherAnimal instanceof BigBeakEntity bigBeak
                && this.isTamed() && bigBeak.isTamed()
                && this.isAlive() && otherAnimal.isAlive()
                && this.getAge() == 0 && otherAnimal.getAge() == 0
                && this.isInLove() && otherAnimal.isInLove()
                && !this.isVehicle() && !otherAnimal.isVehicle()
                && !this.isPassenger() && !otherAnimal.isPassenger();
    }

    @Override
    public void spawnChildFromBreeding(ServerLevel serverLevel, Animal mateAnimal) {
        if (!this.canMate(mateAnimal)) {
            return;
        }

        if (!(this.getBreedOffspring(serverLevel, mateAnimal) instanceof BigBeakEntity bigBeakBaby)) {
            return;
        }

        ItemStack bigBeakEgg = new ItemStack(BGBlocks.BIG_BEAK_EGG.get());
        bigBeakEgg.set(DataComponents.BLOCK_STATE,
                BlockItemStateProperties.EMPTY.with(BigBeakEggBlock.VARIANT, bigBeakBaby.getVariant()));
        ItemEntity itemEntity = new ItemEntity(serverLevel, this.getX(), this.getY(), this.getZ(), bigBeakEgg);
        itemEntity.setDefaultPickUpDelay();
        this.finalizeSpawnChildFromBreeding(serverLevel, mateAnimal, null);
        this.playSound(SoundEvents.SNIFFER_EGG_PLOP, 1.0F, 0.9F + this.random.nextFloat() * 0.2F);
        serverLevel.addFreshEntity(itemEntity);
    }

    @Override
    @org.jetbrains.annotations.Nullable
    public AgeableMob getBreedOffspring(ServerLevel world, AgeableMob otherParent) {

        BigBeakEntity horse = (BigBeakEntity) otherParent;
        BigBeakEntity horse1 = BGEntityTypes.BIG_BEAK.get().create(world);
        if (horse1 != null) {
            int i = this.random.nextInt(9);
            BigBeakVariants variant;
            if (i < 4) {
                variant = this.getVariant();
            } else if (i < 8) {
                variant = horse.getVariant();
            } else {
                variant = Util.getRandom(BigBeakVariants.values(), this.random);
            }

            int j = this.random.nextInt(5);
            Markings markings;
            if (j < 2) {
                markings = this.getMarkings();
            } else if (j < 4) {
                markings = horse.getMarkings();
            } else {
                markings = Util.getRandom(Markings.values(), this.random);
            }

            horse1.setVariantAndMarkings(variant, markings);
            this.setOffspringAttributes(otherParent, horse1);
        }

        return horse1;

    }

    @Override
    public boolean canUseSlot(EquipmentSlot slot) {
        return true;
    }

    @Override
    public boolean isBodyArmorItem(ItemStack stack) {
        Item var3 = stack.getItem();
        if (var3 instanceof CustomAnimalArmorItem animalArmorItem) {
            return animalArmorItem.getBodyType() == CustomAnimalArmorItem.BodyType.BIG_BEAK;
        }

        return false;
    }

    @Override
    protected void setOffspringAttributes(AgeableMob other, AbstractHorse child) {
        this.setOffspringAttribute(other, child, Attributes.MAX_HEALTH, MIN_HEALTH_BONUS, MAX_HEALTH_BONUS);
    }

    private void setOffspringAttribute(AgeableMob other, AbstractHorse child, Holder<Attribute> attribute, double min, double max) {
        double d = createOffspringAttribute(this.getAttributeBaseValue(attribute), other.getAttributeBaseValue(attribute), min, max, this.random);
        Objects.requireNonNull(child.getAttribute(attribute)).setBaseValue(d);
    }

    @org.jetbrains.annotations.Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @org.jetbrains.annotations.Nullable SpawnGroupData spawnGroupData) {
        RandomSource randomsource = level.getRandom();
        BigBeakVariants bigbeak$variant = getRandomBigBeakVariant(level, this.blockPosition());
        BigBeakVariants variant;
        if (spawnGroupData instanceof BigBeakEntity.BigBeakGroupData) {
            bigbeak$variant = ((BigBeakEntity.BigBeakGroupData) spawnGroupData).variant;
        } else {
            bigbeak$variant = Util.getRandom(BigBeakVariants.values(), randomsource);
            spawnGroupData = new BigBeakEntity.BigBeakGroupData(bigbeak$variant);
        }

        this.setVariantAndMarkings(bigbeak$variant, Util.getRandom(Markings.values(), randomsource));
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

    @Override
    public EntityDimensions getDefaultDimensions(Pose pose) {
        return this.isBaby() ? BABY_BASE_DIMENSIONS : super.getDefaultDimensions(pose);
    }

    @Override
    public boolean checkSpawnObstruction(LevelReader world) {
        return world.isUnobstructed(this);
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = this.random.nextInt(100) + 100;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }

    }

    @Override
    protected void updateWalkAnimation(float posDelta) {
        float f = this.getPose() == Pose.STANDING ? Math.min(posDelta * 6.0f, 1.0f) : 0.0f;
        this.walkAnimation.update(f, 0.2f);
    }

    public enum State {
        FLAPPING, IDLE
    }

    public static class BigBeakGroupData extends AgeableMob.AgeableMobGroupData {
        public final BigBeakVariants variant;

        public BigBeakGroupData(BigBeakVariants variant) {
            super(true);
            this.variant = variant;
        }
    }
}
