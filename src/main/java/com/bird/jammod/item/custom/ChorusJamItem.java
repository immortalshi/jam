package com.bird.jammod.item.custom;

import com.bird.jammod.block.ModBlocks;
import com.bird.jammod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Fox;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;

import static com.bird.jammod.block.custom.ChorusJamBlock.USES;

public class ChorusJamItem extends JamItem {
    private static final int MAX_DURABILITY = 4;

    public ChorusJamItem(Properties properties) {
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
                    level.setBlock(placePos, ModBlocks.CHORUS_JAM_BLOCK.get().defaultBlockState().setValue(USES ,usesLeft), 3);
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
            this.playerTp(stack, level, livingEntity);
            int currentDamage = stack.getDamageValue();
            int newDamage = currentDamage + 1;
            stack.setDamageValue(newDamage);
            player.getFoodData().eat(4, 0.3F);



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
        return 8;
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

    public void playerTp(ItemStack stack, Level level, LivingEntity entityLiving) {
        for (int i = 0; i < 16; i++) {
            double d0 = entityLiving.getX() + (entityLiving.getRandom().nextDouble() - 0.5) * 16.0;
            double d1 = Mth.clamp(
                    entityLiving.getY() + (double)(entityLiving.getRandom().nextInt(16) - 8),
                    (double)level.getMinBuildHeight(),
                    (double)(level.getMinBuildHeight() + ((ServerLevel)level).getLogicalHeight() - 1)
            );
            double d2 = entityLiving.getZ() + (entityLiving.getRandom().nextDouble() - 0.5) * 16.0;
            if (entityLiving.isPassenger()) {
                entityLiving.stopRiding();
            }

            Vec3 vec3 = entityLiving.position();
            net.neoforged.neoforge.event.entity.EntityTeleportEvent.ChorusFruit event = net.neoforged.neoforge.event.EventHooks.onChorusFruitTeleport(entityLiving, d0, d1, d2);
            if (entityLiving.randomTeleport(event.getTargetX(), event.getTargetY(), event.getTargetZ(), true)) {
                level.gameEvent(GameEvent.TELEPORT, vec3, GameEvent.Context.of(entityLiving));
                SoundSource soundsource;
                SoundEvent soundevent;
                if (entityLiving instanceof Fox) {
                    soundevent = SoundEvents.FOX_TELEPORT;
                    soundsource = SoundSource.NEUTRAL;
                } else {
                    soundevent = SoundEvents.CHORUS_FRUIT_TELEPORT;
                    soundsource = SoundSource.PLAYERS;
                }

                level.playSound(null, entityLiving.getX(), entityLiving.getY(), entityLiving.getZ(), soundevent, soundsource);
                entityLiving.resetFallDistance();
                break;
            }
        }

        if (entityLiving instanceof Player player) {
            player.resetCurrentImpulseContext();
            player.getCooldowns().addCooldown(this, 20);
        }
    }
}
