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

import static com.bird.jammod.block.custom.MixJamBlock.USES;

public class MixJamItem extends JamItem{

    private static final int MAX_DURABILITY = 4;
    public MixJamItem(Properties properties) {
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
                    player.sendSystemMessage(Component.translatable("Jam已生成:" + ModBlocks.MIX_JAM_BLOCK.get().defaultBlockState()+ ":" + ModBlocks.MIX_JAM_BLOCK.get().defaultBlockState().hasProperty(USES)));
                    level.setBlock(placePos, ModBlocks.MIX_JAM_BLOCK.get().defaultBlockState().setValue(USES ,usesLeft), 3);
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
        if(stack.getDamageValue() < MAX_DURABILITY) {
            player.startUsingItem(usedHand);
            return InteractionResultHolder.consume(stack);
        }
        return InteractionResultHolder.pass(player.getItemInHand(usedHand));
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        Player player = (Player) livingEntity;

        if(!level.isClientSide()) {
            int currentDamage = stack.getDamageValue();
            int newDamage = currentDamage + 1;
            stack.setDamageValue(newDamage);
            player.getFoodData().eat(4, 0.3F);

            double heal =  player.getAttribute(Attributes.MAX_HEALTH).getBaseValue();

//            player.sendSystemMessage(Component.translatable("当前生命:" + heal));

            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 400, 1, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 6000, 0, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 6000, 0, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 2400, 3, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.GLOWING, 600, 1, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 600, 1, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 600, 1, false, false));

            if(heal >= 20) {
                EntityAttributes.setPlayerAttribute(player, Attributes.MAX_HEALTH, true, 10);
            }else {
                EntityAttributes.setPlayerAttribute(player, Attributes.MAX_HEALTH, true, 2);
            }

            EntityAttributes.setPlayerAttribute(player, Attributes.SCALE, false, 2);
            EntityAttributes.setPlayerAttribute(player, Attributes.ENTITY_INTERACTION_RANGE, false, 2);
            EntityAttributes.setPlayerAttribute(player, Attributes.BLOCK_INTERACTION_RANGE, false, 2);
            EntityAttributes.setPlayerAttribute(player, Attributes.ATTACK_DAMAGE, false, 2);
            EntityAttributes.setPlayerAttribute(player, Attributes.ATTACK_KNOCKBACK, true, 1);

            EntityAttributes.setPlayerAttribute(player, Attributes.GRAVITY, true, -0.01);
            EntityAttributes.setPlayerAttribute(player, Attributes.STEP_HEIGHT, false, 2);
            EntityAttributes.setPlayerAttribute(player, Attributes.JUMP_STRENGTH, true, 0.2);
            EntityAttributes.setPlayerAttribute(player, Attributes.FALL_DAMAGE_MULTIPLIER, true, -1);

            BlockPos pos = BlockPos.containing(player.getX(), player.getY(), player.getZ());
            level.playSound(null, pos, ModSounds.JAM_GROW.get(), SoundSource.PLAYERS);

            if(newDamage >= MAX_DURABILITY) {
                ((ServerPlayer) player).connection.send((new ClientboundSetActionBarTextPacket(Component.translatable("Jam真的一滴都不剩了"))));
                return new ItemStack(ModItems.JAM_BOTTLE.get(), 1);
            }else {
                ((ServerPlayer) player).connection.send((new ClientboundSetActionBarTextPacket(Component.translatable("Jam还剩:" +(MAX_DURABILITY - newDamage)))));
                return stack;
            }
        }
        return stack;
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
