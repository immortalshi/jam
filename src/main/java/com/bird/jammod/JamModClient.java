package com.bird.jammod;

import com.bird.jammod.item.ModItems;
import com.bird.jammod.potion.ModPotions;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.Potions;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = JamMod.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = JamMod.MODID, value = Dist.CLIENT)
public class JamModClient {
    public JamModClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        JamMod.LOGGER.info("HELLO FROM CLIENT SETUP");
        JamMod.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }

    @SubscribeEvent
    public static void onBrewingRecipeRegister(RegisterBrewingRecipesEvent event) {
        PotionBrewing.Builder builder = event.getBuilder();
        builder.addMix(Potions.AWKWARD, ModItems.MIX_JAM.get(), ModPotions.MIX_POTION);
        builder.addMix(Potions.AWKWARD, ModItems.CAKE_SLICE.get(), ModPotions.SMALL_POTION);
        builder.addMix(Potions.AWKWARD, ModItems.ENCHANTED_GOLDEN_APPLE_JAM.get(), ModPotions.RESTORE_POTION);
    }
}
