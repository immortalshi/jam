package com.bird.jammod.block.custom;

import net.minecraft.world.level.block.state.BlockState;

public interface IJamBlockWithUses {
    int getUses(BlockState state);
}
