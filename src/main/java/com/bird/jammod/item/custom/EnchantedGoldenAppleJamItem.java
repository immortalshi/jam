package com.bird.jammod.item.custom;

import com.bird.jammod.block.ModBlocks;
import com.bird.jammod.item.ModItems;
import com.bird.jammod.sound.ModSounds;
import com.bird.jammod.utils.EntityAttributes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;

import static com.bird.jammod.block.custom.EnchantedGoldenAppleBlock.USES;

public class EnchantedGoldenAppleJamItem extends JamItem {
    private static final int MAX_DURABILITY = 4;

    public EnchantedGoldenAppleJamItem(Properties properties) {
        super(properties.durability(MAX_DURABILITY).stacksTo(1));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        ItemStack stack = context.getItemInHand();
        if(!level.isClientSide) {

            if (player != null && player.isShiftKeyDown()) {
                BlockPos placePos = pos.relative(context.getClickedFace());
                if (level.isEmptyBlock(placePos)) {
                    int usesLeft = MAX_DURABILITY - stack.getDamageValue();
                    level.setBlock(placePos, ModBlocks.ENCHANTED_GOLDEN_APPLE_JAM_BLOCK.get().defaultBlockState().setValue(USES ,usesLeft), 3);
                    level.playSound(null, placePos, SoundType.GLASS.getFallSound(), SoundSource.BLOCKS);
                    context.getItemInHand().shrink(1);
                    return InteractionResult.SUCCESS;
                }
            }
            return InteractionResult.PASS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
//        return super.use(level, player, usedHand);
        ItemStack stack = player.getItemInHand(usedHand);
        if (stack.getDamageValue() < MAX_DURABILITY) {
            player.startUsingItem(usedHand);
            return InteractionResultHolder.consume(stack);
        }
        return InteractionResultHolder.pass(player.getItemInHand(usedHand));
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        Player player = (Player) livingEntity;

        if (!level.isClientSide()) {
            int currentDamage = stack.getDamageValue();
            int newDamage = currentDamage + 1;
            stack.setDamageValue(newDamage);
            player.getFoodData().eat(2, 0.1F);

            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1500, 0, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1500, 0, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 3, false, false));


            EntityAttributes.resetPlayerAttribute(player, Attributes.SCALE);
            EntityAttributes.resetPlayerAttribute(player, Attributes.ENTITY_INTERACTION_RANGE);
            EntityAttributes.resetPlayerAttribute(player, Attributes.BLOCK_INTERACTION_RANGE);
            EntityAttributes.resetPlayerAttribute(player, Attributes.ATTACK_DAMAGE);
            EntityAttributes.resetPlayerAttribute(player, Attributes.ATTACK_KNOCKBACK);
            EntityAttributes.resetPlayerAttribute(player, Attributes.MAX_HEALTH);
            EntityAttributes.resetPlayerAttribute(player, Attributes.GRAVITY);
            EntityAttributes.resetPlayerAttribute(player, Attributes.STEP_HEIGHT);
            EntityAttributes.resetPlayerAttribute(player, Attributes.JUMP_STRENGTH);
            EntityAttributes.resetPlayerAttribute(player, Attributes.FALL_DAMAGE_MULTIPLIER);


            BlockPos pos = BlockPos.containing(player.getX(), player.getY(), player.getZ());
            level.playSound(null, pos, ModSounds.JAM_GROW.get(), SoundSource.PLAYERS);

            if (newDamage >= MAX_DURABILITY) {
                ((ServerPlayer) player).connection.send((new ClientboundSetActionBarTextPacket(Component.translatable("Jam真的一滴都不剩了"))));
                /*if(player instanceof ServerPlayer serverPlayer) {
                    ((ServerPlayer) player).connection.send((new ClientboundSetTitleTextPacket(Component.translatable("Jam真的一滴都不剩了"))));
                }*/
                return new ItemStack(ModItems.JAM_BOTTLE.get(), 1);
            } else {
                ((ServerPlayer) player).connection.send((new ClientboundSetActionBarTextPacket(Component.translatable("Jam还剩:" + (MAX_DURABILITY - newDamage)))));
//                player.sendSystemMessage(Component.translatable("Jam还剩:" + (MAX_DURABILITY - newDamage)));
                return stack;
            }
        }
        return stack;
//        return super.finishUsingItem(stack, level, livingEntity);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 32;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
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
