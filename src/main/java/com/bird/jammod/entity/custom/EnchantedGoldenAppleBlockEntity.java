package com.bird.jammod.entity.custom;

import com.bird.jammod.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class EnchantedGoldenAppleBlockEntity extends BlockEntity {
    public EnchantedGoldenAppleBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.ENCHANTED_GOLDEN_APPLE_JAM_BLOCK_ENTITY.get(), pos, blockState);
    }
}
