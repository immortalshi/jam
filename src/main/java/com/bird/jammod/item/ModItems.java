package com.bird.jammod.item;

import com.bird.jammod.JamMod;
import com.bird.jammod.item.custom.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, JamMod.MODID);

    public static final Supplier<Item> RED_INGOT = ITEMS.register("red_ingot",() -> new Item(new Item.Properties()));

    public static final Supplier<Item> CAKE_SLICE = ITEMS.register("cake_slice",() -> new CakeSliceItem(new Item.Properties()));
    public static final Supplier<Item> APPLE_SLICE = ITEMS.register("apple_slice",() -> new Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                    .nutrition(1)
                    .saturationModifier(0.3F)
                    .effect(new MobEffectInstance(MobEffects.SATURATION, 600, 0, false, false),1f)
                    .alwaysEdible().fast().build())));
    public static final Supplier<Item> GOLDEN_APPLE_SLICE = ITEMS.register("golden_apple_slice",() -> new Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                    .nutrition(1)
                    .saturationModifier(0.3F)
                    .effect(new MobEffectInstance(MobEffects.REGENERATION, 25, 1, false, false),1f)
                    .effect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 0, false, false),1f)
                    .alwaysEdible().fast().build())));
    public static final Supplier<Item> ENCHANTED_GOLDEN_APPLE_SLICE = ITEMS.register("enchanted_golden_apple_slice",() -> new Item(new Item.Properties()
            .food(new FoodProperties.Builder()
                    .nutrition(1)
                    .saturationModifier(0.3F)
                    .effect(new MobEffectInstance(MobEffects.REGENERATION, 100, 1), 1.0F)
                    .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 1500, 0), 1.0F)
                    .effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1500, 0), 1.0F)
                    .effect(new MobEffectInstance(MobEffects.ABSORPTION, 600, 3), 1.0F)
                    .alwaysEdible().fast().build()).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));

    public static final Supplier<Item> JAM_BOTTLE = ITEMS.register("jam_bottle",() -> new JamBottleItem(new Item.Properties()));
    public static final Supplier<Item> BERRY_JAM = ITEMS.register("berry_jam",() -> new BerryJamItem(new Item.Properties()));
    public static final Supplier<Item> LIGHT_BERRY_JAM = ITEMS.register("light_berry_jam",() -> new LightBerryJamItem(new Item.Properties()));
    public static final Supplier<Item> CHORUS_JAM = ITEMS.register("chorus_jam",() -> new ChorusJamItem(new Item.Properties()));
    public static final Supplier<Item> APPLE_JAM = ITEMS.register("apple_jam",() -> new AppleJamItem(new Item.Properties()));
    public static final Supplier<Item> GOLDEN_APPLE_JAM = ITEMS.register("golden_apple_jam",() -> new GoldenAppleJamItem(new Item.Properties()));
    public static final Supplier<Item> ENCHANTED_GOLDEN_APPLE_JAM = ITEMS.register("enchanted_golden_apple_jam",() -> new EnchantedGoldenAppleJamItem(new Item.Properties()));
    public static final Supplier<Item> MIX_JAM   = ITEMS.register("mix_jam",() -> new MixJamItem(new Item.Properties()));
    public static final Supplier<Item> POPPY_JAM = ITEMS.register("poppy_jam",() -> new PoppyJamItem(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
