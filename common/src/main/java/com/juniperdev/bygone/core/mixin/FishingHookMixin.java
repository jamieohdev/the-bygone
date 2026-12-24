package com.juniperdev.bygone.core.mixin;

import com.juniperdev.bygone.common.item.BaitwormWaterEffect;
import com.juniperdev.bygone.core.registry.BGFishingTables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.storage.loot.LootTable;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FishingHook.class)
public abstract class FishingHookMixin extends Projectile {
    @Shadow
    private int timeUntilLured;

    protected FishingHookMixin(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(
            method = "catchingFish",
            slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/projectile/FishingHook;lureSpeed:I")),
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/entity/projectile/FishingHook;timeUntilLured:I",
                    opcode = Opcodes.PUTFIELD,
                    shift = At.Shift.AFTER
            )
    )
    private void reduceFishingTimeInBaitwormWater(BlockPos pos, CallbackInfo ci) {
        if (this.timeUntilLured > 20 && this.level() instanceof ServerLevel serverLevel
                && BaitwormWaterEffect.isInBaitwormWater(serverLevel, this.blockPosition())) {
            this.timeUntilLured = Math.max(this.timeUntilLured / 2, 20);
        }
    }

    @ModifyArg(
            method = "retrieve",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/ReloadableServerRegistries$Holder;getLootTable(Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/world/level/storage/loot/LootTable;"
            ),
            index = 0
    )
    private ResourceKey<LootTable> modifyFishingLootTable(ResourceKey<LootTable> original) {
        if (this.level() instanceof ServerLevel serverLevel) {
            BlockPos pos = this.blockPosition();
            Holder<Biome> biomeHolder = serverLevel.getBiome(pos);

            boolean isInBaitwormWater = BaitwormWaterEffect.isInBaitwormWater(serverLevel, pos);
            boolean useRareTable = isInBaitwormWater && serverLevel.random.nextFloat() < 0.5F;

            ResourceKey<LootTable> customTable = BGFishingTables.getFishingTableForBiome(biomeHolder, useRareTable);
            if (customTable != null) {
                return customTable;
            }
        }

        return original;
    }
}
