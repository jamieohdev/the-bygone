package com.juniperdev.bygone.common.block;

import com.juniperdev.bygone.common.block.entity.SprinklerEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class SprinklerBlock extends BaseEntityBlock {
    public static final VoxelShape SHAPE = Block.box(5.0F, 0.0F, 5.0F, 11.0F, 6.0F, 11.0F);
    public static final IntegerProperty AGE = BlockStateProperties.AGE_7;
    public static final MapCodec<SprinklerBlock> CODEC = simpleCodec(SprinklerBlock::new);

    public SprinklerBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any().setValue(AGE, 0));
    }

    private static boolean fertilize(ServerLevel level, BlockPos pos, ItemStack stack, Player player) {
        Iterable<BlockPos> area = BlockPos.betweenClosed(pos.offset(-15, 0, -15), pos.offset(15, 1, 15));
        boolean foundCrop = false;
        for (int i = 0; i < 2; i++) {
            for (BlockPos target : area) {
                BlockState state = level.getBlockState(target);
                if (!(state.getBlock() instanceof AmaranthCropBlock crop) || crop.isMaxAge(state)) continue;

                if (!foundCrop) {
                    foundCrop = true;
                    stack.consume(1, player);
                    if (level.random.nextInt(4) != 1) return true;
                }
                if (level.random.nextFloat() <= 0.3 && crop.isBonemealSuccess(level, level.random, target, state)) {
                    crop.performBonemeal(level, level.random, target, state);
                    level.levelEvent(1505, target, 15);
                }
            }
            if (!foundCrop) return false;
        }
        return true;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected MapCodec<SprinklerBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SprinklerEntity(pos, state);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level world, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Items.BONE_MEAL)) {
            return hand == InteractionHand.MAIN_HAND && state.getValue(AGE) < 2
                    ? ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION : ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (world instanceof ServerLevel level && !fertilize(level, pos, stack, player)) return ItemInteractionResult.FAIL;
        return ItemInteractionResult.sidedSuccess(world.isClientSide);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }
}
