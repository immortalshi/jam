package com.bird.jammod.item.custom;

import com.bird.jammod.sound.ModSounds;
import com.bird.jammod.utils.EntityAttributes;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public class CakeSliceItem extends Item {
    public CakeSliceItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        player.startUsingItem(usedHand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        Player player = (Player) livingEntity;

        if (!level.isClientSide()) {

            double heal =  player.getAttribute(Attributes.MAX_HEALTH).getBaseValue();

//            player.sendSystemMessage(Component.translatable("当前生命:" + heal));


           if(heal <= 20) {
               EntityAttributes.setPlayerAttribute(player, Attributes.MAX_HEALTH, true, -2);
           }else {
               EntityAttributes.setPlayerAttribute(player, Attributes.MAX_HEALTH, true, -10);
           }
            EntityAttributes.setPlayerAttribute(player, Attributes.SCALE, false, 0.5);
            EntityAttributes.setPlayerAttribute(player, Attributes.ENTITY_INTERACTION_RANGE, false, 0.5);
            EntityAttributes.setPlayerAttribute(player, Attributes.BLOCK_INTERACTION_RANGE, false, 0.5);
            EntityAttributes.setPlayerAttribute(player, Attributes.ATTACK_DAMAGE, false, 0.5);
            EntityAttributes.setPlayerAttribute(player, Attributes.ATTACK_KNOCKBACK, true, -1);
            EntityAttributes.setPlayerAttribute(player, Attributes.GRAVITY, true, 0.01);
            EntityAttributes.setPlayerAttribute(player, Attributes.STEP_HEIGHT, false, 0.5);
            EntityAttributes.setPlayerAttribute(player, Attributes.JUMP_STRENGTH, true, -0.2);
            EntityAttributes.setPlayerAttribute(player, Attributes.FALL_DAMAGE_MULTIPLIER, true, 1);

            BlockPos pos = BlockPos.containing(player.getX(), player.getY(), player.getZ());
            level.playSound(null, pos, ModSounds.JAM_GROW.get(), SoundSource.PLAYERS);
        }
        return stack;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 32;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.EAT;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return stack.getDamageValue() > 0;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0x1E90FF;
    }
}
