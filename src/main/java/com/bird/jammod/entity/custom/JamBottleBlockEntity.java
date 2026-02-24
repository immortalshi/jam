package com.bird.jammod.entity.custom;

import com.bird.jammod.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class JamBottleBlockEntity extends BlockEntity {
    public JamBottleBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.JAM_BOTTLE_BLOCK_ENTITY.get(), pos, blockState);
    }
}
