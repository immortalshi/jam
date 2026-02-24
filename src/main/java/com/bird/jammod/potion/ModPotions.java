package com.bird.jammod.potion;

import com.bird.jammod.effect.ModEffects;
import com.bird.jammod.JamMod;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(Registries.POTION, JamMod.MODID);

    public static final Holder<Potion> MIX_POTION = POTIONS.register("mix_potion",
            () -> new Potion(new MobEffectInstance(ModEffects.MIX_EFFECT, 21, 0)));

    public static final Holder<Potion> SMALL_POTION = POTIONS.register("small_potion",
            () -> new Potion(new MobEffectInstance(ModEffects.SMALL_EFFECT, 21, 0)));

    public static final Holder<Potion> RESTORE_POTION = POTIONS.register("restore_potion",
            () -> new Potion(new MobEffectInstance(ModEffects.RESTORE_EFFECT, 21, 0)));

    public static void register(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}
