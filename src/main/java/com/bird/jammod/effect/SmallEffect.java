package com.bird.jammod.effect;

import com.bird.jammod.utils.EntityAttributes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.NotNull;

public class SmallEffect extends MobEffect {
    protected SmallEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(@NotNull LivingEntity player, int amplifier) {
        EntityAttributes.setPlayerAttribute(player, Attributes.SCALE, false, 0.5);
        EntityAttributes.setPlayerAttribute(player, Attributes.ENTITY_INTERACTION_RANGE, false, 0.5);
        EntityAttributes.setPlayerAttribute(player, Attributes.BLOCK_INTERACTION_RANGE, false, 0.5);
        EntityAttributes.setPlayerAttribute(player, Attributes.ATTACK_DAMAGE, false, 0.5);
        EntityAttributes.setPlayerAttribute(player, Attributes.ATTACK_KNOCKBACK, true, -1);
        EntityAttributes.setPlayerAttribute(player, Attributes.GRAVITY, true, 0.01);
        EntityAttributes.setPlayerAttribute(player, Attributes.STEP_HEIGHT, false, 0.5);
        EntityAttributes.setPlayerAttribute(player, Attributes.JUMP_STRENGTH, true, -0.2);
        EntityAttributes.setPlayerAttribute(player, Attributes.FALL_DAMAGE_MULTIPLIER, true, 1);


        return super.applyEffectTick(player, amplifier);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return  duration % 20 == 0;
    }
}
