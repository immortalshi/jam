package com.bird.jammod.item.custom;

import com.bird.jammod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;

public class JamBottleItem extends JamItem {
    public JamBottleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        if(!level.isClientSide) {

            if (player != null && player.isShiftKeyDown()) {
                BlockPos placePos = pos.relative(context.getClickedFace());
                if (level.isEmptyBlock(placePos)) {
                    level.setBlock(placePos, ModBlocks.JAM_BOTTLE_BLOCK.get().defaultBlockState(), 3);
                    level.playSound(null, placePos, SoundType.GLASS.getFallSound(),SoundSource.BLOCKS);
                    context.getItemInHand().shrink(1);
                    return InteractionResult.SUCCESS;
                }
            }


            return InteractionResult.PASS;
        }
        return InteractionResult.PASS;
    }
}
