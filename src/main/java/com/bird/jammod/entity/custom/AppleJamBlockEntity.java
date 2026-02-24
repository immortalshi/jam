package com.bird.jammod.entity.custom;

import com.bird.jammod.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class AppleJamBlockEntity extends BlockEntity {
    public AppleJamBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.APPLE_JAM_BLOCK_ENTITY.get(), pos, blockState);
    }
}
