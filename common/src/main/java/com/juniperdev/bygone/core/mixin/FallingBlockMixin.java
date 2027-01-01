package com.juniperdev.bygone.core.mixin;

import com.juniperdev.bygone.core.registry.BGDimensions;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.BrushableBlock;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// :p
@Mixin(value = { FallingBlock.class, BrushableBlock.class })
public abstract class FallingBlockMixin{
    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/FallingBlock;isFree(Lnet/minecraft/world/level/block/state/BlockState;)Z"))
    private boolean floatInBygone(boolean fall, BlockState same, ServerLevel level, BlockPos pos, RandomSource rand){
        return fall && !level.dimension().equals(BGDimensions.BYGONE_LEVEL_KEY);
    }
}
