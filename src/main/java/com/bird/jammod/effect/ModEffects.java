package com.bird.jammod.effect;

import com.bird.jammod.JamMod;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEffects {
    public  static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, JamMod.MODID);

    public static final Holder<MobEffect> MIX_EFFECT = EFFECTS.register("mix_effect",
            () -> new MixEffect(MobEffectCategory.BENEFICIAL, 0xFFC0CB));

    public static final Holder<MobEffect> SMALL_EFFECT = EFFECTS.register("small_effect",
            () -> new SmallEffect(MobEffectCategory.BENEFICIAL, 0xFFFFFF));

    public static final Holder<MobEffect> RESTORE_EFFECT = EFFECTS.register("restore_effect",
            () -> new RestoreEffect(MobEffectCategory.BENEFICIAL, 0x1E90FF));

    public static void register(IEventBus eventBus) {
        EFFECTS.register(eventBus);
    }
}
