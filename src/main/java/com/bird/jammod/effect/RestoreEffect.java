package com.bird.jammod.effect;

import com.bird.jammod.utils.EntityAttributes;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.jetbrains.annotations.NotNull;

public class RestoreEffect extends MobEffect {
    protected RestoreEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
    @Override
    public boolean applyEffectTick(@NotNull LivingEntity player, int amplifier) {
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


        return super.applyEffectTick(player, amplifier);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return  duration % 20 == 0;
    }
}