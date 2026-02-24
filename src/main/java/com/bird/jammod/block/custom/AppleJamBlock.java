package com.bird.jammod.block.custom;

import com.bird.jammod.block.ModBlocks;
import com.bird.jammod.entity.custom.AppleJamBlockEntity;
import com.bird.jammod.item.ModItems;
import com.bird.jammod.utils.EntityAttributes;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class AppleJamBlock extends JamBlock implements SimpleWaterloggedBlock {

    public static final IntegerProperty USES = IntegerProperty.create("uses", 0, 4);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final MapCodec<AppleJamBlock> CODEC = simpleCodec(AppleJamBlock::new);

    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final double[][] SHAPE = {
            {6, 0, 6, 10, 0.5, 10},
            {6, 7.5, 6, 10, 8, 10},
            {6, 0.5, 6, 10, 7.5, 10},
            {5.5, 0, 6, 6, 8, 10},
            {10, 0, 6, 10.5, 8, 10},
            {5.5, 0, 5.5, 10.5, 8, 6},
            {5.5, 0, 10, 10.5, 8, 10.5},
            {6.5, 8, 6.5, 9.5, 9.5, 9.5},
            {6, 9.5, 6, 10, 10, 10},
            {7, 8.5, 7, 9, 11, 9}
    };

    /*   public static final VoxelShape SHAPE = Shapes.or(
               Block.box(6, 0, 6, 10, 0.5, 10),
               Block.box(6, 7.5, 6, 10, 8, 10),
               Block.box(6, 0.5, 6, 10, 7.5, 10),
               Block.box(5.5, 0, 6, 6, 8, 10),
               Block.box(10, 0, 6, 10.5, 8, 10),
               Block.box(5.5, 0, 5.5, 10.5, 8, 6),
               Block.box(5.5, 0, 10, 10.5, 8, 10.5),
               Block.box(6.5, 8, 6.5, 9.5, 9.5, 9.5),
               Block.box(6, 9.5, 6, 10, 10, 10),
               Block.box(7, 8.5, 7, 9, 11, 9)
               );*/
    public AppleJamBlock(Properties properties) {
        super(properties);
        registerDefaultState(
                defaultBlockState().setValue(FACING, Direction.NORTH).setValue(USES, 4).setValue(WATERLOGGED, false)
        );
    }

    @Override
    public int getUses(BlockState state) {
        return state.getValue(USES);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {

        return this.defaultBlockState()
                .setValue(FACING, Direction.NORTH).setValue(USES, 4).setValue(WATERLOGGED, false);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING).add(USES).add(WATERLOGGED);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction direction = state.getValue(FACING);
        return switch (direction) {
            case NORTH -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 0);
            case EAST -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 90);
            case SOUTH -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 180);
            case WEST -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 270);

            default -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 0);
        };
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new AppleJamBlockEntity(pos, state);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        List<ItemStack> drops = super.getDrops(state, params);

        // 可以根据方块实体获取更多信息，例如存储的果酱类型
      /*  BlockEntity blockEntity = params.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (blockEntity instanceof AppleJamBlockEntity appleJamBlockEntity) {
            // 可以根据实体的状态添加不同类型的果酱瓶
            drops.add(new ItemStack(ModItems.APPLE_JAM.get()));
        }*/
        ItemStack stack;
        if(state.getValue(USES) > 0) {
            stack = new ItemStack(ModItems.APPLE_JAM.get());
            stack.setDamageValue(4 - state.getValue(USES));
            drops.add(stack);
        }else {
            stack = new ItemStack(ModItems.JAM_BOTTLE.get());
            drops.add(stack);
        }

        return drops;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if(!level.isClientSide) {
            int currentUses = state.getValue(USES);
            if (currentUses > 0) {
                // 减少使用次数
                if(stack.getItem() == Items.BREAD) {
                    BlockState newState = state.setValue(USES, currentUses - 1);
                    int newUses = newState.getValue(USES);
                    if(newUses > 0) {
                        ((ServerPlayer) player).connection.send((new ClientboundSetActionBarTextPacket(Component.translatable("Jam还剩:" + newUses))));
                        level.setBlock(pos, newState, 3); // 3 是更新标志
                    }else {
                        ((ServerPlayer) player).connection.send((new ClientboundSetActionBarTextPacket(Component.translatable("Jam真的一滴都不剩了"))));
                        level.removeBlock(pos, false);
                        level.setBlock(pos, ModBlocks.JAM_BOTTLE_BLOCK.get()
                                .defaultBlockState().setValue(JamBottleBlock.FACING, state.getValue(FACING)), 3); // 3 是更新标志
                    }
                    return ItemInteractionResult.SUCCESS;
                }
                return ItemInteractionResult.FAIL;
            }
            // 如果已经用完，可以选择其他操作或返回失败
            return ItemInteractionResult.FAIL;
        }
        return ItemInteractionResult.FAIL;
    }
}
