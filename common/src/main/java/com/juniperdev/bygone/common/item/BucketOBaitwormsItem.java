package com.juniperdev.bygone.common.item;

import com.juniperdev.bygone.core.registry.BGBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class BucketOBaitwormsItem extends Item {
    private static final int EFFECT_RADIUS = 5;
    private static final int EFFECT_DURATION = 1200;

    public BucketOBaitwormsItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hit.getType() != HitResult.Type.BLOCK) return InteractionResultHolder.pass(stack);

        BlockPos pos = hit.getBlockPos();
        boolean water = level.isWaterAt(pos);
        if (!water && !level.getBlockState(pos).is(BGBlocks.UMBRAL_SOIL.get())) return InteractionResultHolder.pass(stack);

        if (level instanceof ServerLevel serverLevel) {
            if (water) {
                BaitwormWaterEffect.addEffect(serverLevel, pos, EFFECT_RADIUS, EFFECT_DURATION);
            } else {
                level.setBlock(pos, BGBlocks.WRIGGLING_SOIL.get().defaultBlockState(), 3);
            }
            level.playSound(null, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
            if (!player.getAbilities().instabuild) stack = new ItemStack(Items.BUCKET);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }
}
