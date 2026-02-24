package com.bird.jammod.effect;

import com.bird.jammod.utils.EntityAttributes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class MixEffect extends MobEffect {
    protected MixEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean applyEffectTick(LivingEntity player, int amplifier) {
        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 400, 1, false, false));
        EntityAttributes.setPlayerAttribute(player, Attributes.FOLLOW_RANGE, false, 2);
        EntityAttributes.setPlayerAttribute(player, Attributes.MAX_HEALTH, true, 10);

        EntityAttributes.setPlayerAttribute(player, Attributes.ENTITY_INTERACTION_RANGE, false, 2);
        EntityAttributes.setPlayerAttribute(player, Attributes.BLOCK_INTERACTION_RANGE, false, 2);
        EntityAttributes.setPlayerAttribute(player, Attributes.ATTACK_DAMAGE, false, 2);
        EntityAttributes.setPlayerAttribute(player, Attributes.ATTACK_KNOCKBACK, true, 1);
        EntityAttributes.setPlayerAttribute(player, Attributes.GRAVITY, true, -0.01);
        EntityAttributes.setPlayerAttribute(player, Attributes.STEP_HEIGHT, false, 2 );
        EntityAttributes.setPlayerAttribute(player, Attributes.JUMP_STRENGTH, true, 0.2);
        EntityAttributes.setPlayerAttribute(player, Attributes.FALL_DAMAGE_MULTIPLIER, true, -1);
        EntityAttributes.setPlayerAttribute(player, Attributes.SCALE, false, 2);

        return super.applyEffectTick(player, amplifier);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return  duration % 20 == 0;
    }
}
