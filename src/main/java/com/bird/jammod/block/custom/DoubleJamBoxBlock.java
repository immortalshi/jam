package com.bird.jammod.block.custom;

import com.bird.jammod.entity.ModBlockEntities;
import com.bird.jammod.entity.custom.DoubleJamBoxBlockEntity;
import com.bird.jammod.item.custom.JamItem;
import com.bird.jammod.utils.EntityAttributes;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DoubleJamBoxBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {

    public static final MapCodec<DoubleJamBoxBlock> CODEC = simpleCodec(DoubleJamBoxBlock::new);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final ResourceLocation CONTENTS = ResourceLocation.withDefaultNamespace("contents");

    public static final double[][] SHAPE = {
            {0.5, 0.5, 12.5, 15.5, 2.5, 13.5},
            {0, 0.5, 8.5, 0.5, 2.5, 13.5},
            {15.5, 0.5, 8.5, 16, 2.5, 13.5},
            {0.5, 2.5, 7.5, 15.5, 4.5, 8.5},
            {0.5, 2.5, 2.5, 15.5, 4.5, 3.5},
            {0, 2.5, 2.5, 0.5, 4.5, 8.5},
            {15.5, 2.5, 2.5, 16, 4.5, 8.5},
            {0, 0.5, 2.5, 16, 2.5, 8.5},
            {0, 0, 2.5, 16, 0.5, 13.5}
    };
    public DoubleJamBoxBlock(Properties properties) {
        super(properties);
        registerDefaultState(
                defaultBlockState().setValue(FACING, Direction.NORTH).setValue(WATERLOGGED, false)
        );
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {

        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection()).setValue(WATERLOGGED, false);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING).add(WATERLOGGED);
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
            case EAST -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 270);
            case SOUTH -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 180);
            case WEST -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 90);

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
        return new DoubleJamBoxBlockEntity(pos, state);
    }

/*    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        List<ItemStack> drops = super.getDrops(state, params);

        Level level = params.getLevel();
        BlockPos pos = params.getParameter(LootContextParams.);
        BlockEntity blockEntity = level.getBlockEntity(pos);

        // 可以根据方块实体获取更多信息，例如存储的果酱类型
        return drops;
    }*/

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        BlockEntity blockentity = level.getBlockEntity(pos);
        if (blockentity instanceof DoubleJamBoxBlockEntity doubleJamBoxBlockEntity) {
            if (!level.isClientSide && !doubleJamBoxBlockEntity.isEmpty()) {
                ItemStack itemstack = new ItemStack(this);
                itemstack.applyComponents(blockentity.collectComponents());
                ItemEntity itementity = new ItemEntity(
                        level, (double)pos.getX() + 0.5, (double)pos.getY() + 0.5, (double)pos.getZ() + 0.5, itemstack
                );
                itementity.setDefaultPickUpDelay();
                level.addFreshEntity(itementity);
            } else {
                ((DoubleJamBoxBlockEntity) blockentity).unpackLootTable(player);
            }
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        BlockEntity blockentity = params.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        /*if (blockentity instanceof DoubleJamBoxBlockEntity doubleJamBoxBlockEntity) {
            params = params.withDynamicDrop(CONTENTS, p_56219_ -> {
                for (int i = 0; i < shulkerboxblockentity.getContainerSize(); i++) {
                    p_56219_.accept(shulkerboxblockentity.getItem(i));
                }
            });
        }*/

        if (blockentity instanceof DoubleJamBoxBlockEntity doubleJamBoxBlockEntity) {
            params = params.withDynamicDrop(CONTENTS, p_56219_ -> {
                for (int i = 0; i < doubleJamBoxBlockEntity.getContainerSize(); i++) {
                    p_56219_.accept(doubleJamBoxBlockEntity.getItem(i));
                }
            });
        }

        return super.getDrops(state, params);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        ItemStack itemstack = super.getCloneItemStack(level, pos, state);
        level.getBlockEntity(pos, ModBlockEntities.DOUBLE_JAM_BOX_BLOCK_ENTITY.get()).ifPresent(e ->
                e.saveToItem(itemstack, level.registryAccess())); // 将方块实体数据保存到物品中
        return itemstack;
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock())) {
            BlockEntity blockentity = level.getBlockEntity(pos);
            super.onRemove(state, level, pos, newState, isMoving);
            if (blockentity instanceof DoubleJamBoxBlockEntity) {
                level.updateNeighbourForOutputSignal(pos, state.getBlock());
            }
        }
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        Item item = stack.getItem();
        if (item instanceof JamItem jamItem) {
//            player.displayClientMessage(Component.nullToEmpty("true"), true);
            if(!level.isClientSide) {
                BlockEntity blockEntity = level.getBlockEntity(pos);
                if(blockEntity instanceof DoubleJamBoxBlockEntity doubleJamBoxBlockEntity) {
                    int emptySlot = ((DoubleJamBoxBlockEntity) blockEntity).findFirstEmptySlot();
                    if(emptySlot >= 0) {
                        ((DoubleJamBoxBlockEntity) blockEntity).setJamSlot(emptySlot, stack.split(1).copy());
//                        player.sendSystemMessage(Component.translatable(stack.copy() + ":" + item));
//                        stack.shrink(1);
                        player.setItemInHand(hand, stack);
                        level.blockEntityChanged(pos);
                        level.sendBlockUpdated(pos, state, state, 2);
                        level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1.0f, 1.0f);
                        return ItemInteractionResult.SUCCESS;
                    }
                }
                else {
                    return ItemInteractionResult.FAIL;
                }
            }
            return ItemInteractionResult.SUCCESS;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);

    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        super.useWithoutItem(state, level, pos, player, hitResult);
        if (!level.isClientSide) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof DoubleJamBoxBlockEntity doubleJamBoxBlockEntity) {
                int lastFilledSlot = doubleJamBoxBlockEntity.getLastFilledSlot();
                if (lastFilledSlot >= 0) {
                    ItemStack jamStack = doubleJamBoxBlockEntity.getJamSlot(lastFilledSlot);
                    if (!jamStack.isEmpty()) {
                        player.getInventory().placeItemBackInInventory(jamStack);
                        doubleJamBoxBlockEntity.removeJamSlot(lastFilledSlot);
                        level.blockEntityChanged(pos);
                        level.sendBlockUpdated(pos, state, state, 2);
                        level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 1.0f, 1.0f);
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return InteractionResult.PASS;
    }

}
