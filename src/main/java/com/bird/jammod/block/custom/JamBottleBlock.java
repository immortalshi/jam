package com.bird.jammod.block.custom;

import com.bird.jammod.entity.custom.JamBottleBlockEntity;
import com.bird.jammod.item.ModItems;
import com.bird.jammod.utils.EntityAttributes;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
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
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class JamBottleBlock extends JamBlock {
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final MapCodec<JamBottleBlock> CODEC = simpleCodec(JamBottleBlock::new);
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

    public JamBottleBlock(Properties properties) {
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
                .setValue(FACING, Direction.NORTH).setValue(WATERLOGGED, false);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING).add(WATERLOGGED);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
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

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return  new JamBottleBlockEntity(pos, state);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
//        return super.getDrops(state, params);
        List<ItemStack> drops = super.getDrops(state, params);

        // 可以根据方块实体获取更多信息，例如存储的果酱类型
        BlockEntity blockEntity = params.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (blockEntity instanceof JamBottleBlockEntity jamBottleBE) {
            // 可以根据实体的状态添加不同类型的果酱瓶
            drops.add(new ItemStack(ModItems.JAM_BOTTLE.get()));
        }
        return drops;
    }


    /*   @Override
    protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public float getShadeBrightness(BlockState state, BlockGetter level, BlockPos pos) {
        return 1.0f;  // 让光线完全通过
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return true;  // 传播天空光
    }

    @Override
    public int getLightBlock(BlockState state, BlockGetter level, BlockPos pos) {
        return 0;  // 不阻挡任何光线
    }*/
}
