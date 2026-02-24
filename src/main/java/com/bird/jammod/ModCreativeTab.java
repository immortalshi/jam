package com.bird.jammod;

import com.bird.jammod.block.ModBlocks;
import com.bird.jammod.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTab {
    // 对应的注册器
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, JamMod.MODID);
    // 这个string是鼠标移动到tab上的显示的内容。
    public static final String BALL_MOD_TAB_STRING = "itemGroup.jammod";
    // 添加一个tab，title标题，icon显示图标，displayItem是指tab中添加的内容，这里传入一个lammabd表达式，通过poutput添加物品，这里添加了我们的ruby
    public static final Supplier<CreativeModeTab> BALL_TAB = CREATIVE_MODE_TABS.register("jammod",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.jammod"))
                    .withTabsBefore(CreativeModeTabs.COMBAT)
                    .icon(() -> ModItems.JAM_BOTTLE.get().asItem().getDefaultInstance())
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.CAKE_SLICE.get());
                        pOutput.accept(ModItems.APPLE_SLICE.get());
                        pOutput.accept(ModItems.GOLDEN_APPLE_SLICE.get());
                        pOutput.accept(ModItems.ENCHANTED_GOLDEN_APPLE_SLICE.get());
                        pOutput.accept(ModItems.JAM_BOTTLE.get());
                        pOutput.accept(ModItems.BERRY_JAM.get());
                        pOutput.accept(ModItems.LIGHT_BERRY_JAM.get());
                        pOutput.accept(ModItems.CHORUS_JAM.get());
                        pOutput.accept(ModItems.APPLE_JAM.get());
                        pOutput.accept(ModItems.GOLDEN_APPLE_JAM.get());
                        pOutput.accept(ModItems.ENCHANTED_GOLDEN_APPLE_JAM.get());
                        pOutput.accept(ModItems.MIX_JAM.get());
                        pOutput.accept(ModItems.POPPY_JAM.get());
                        pOutput.accept(ModBlocks.DOUBLE_JAM_BOX_BLOCK.get().asItem());
                        pOutput.accept(ModBlocks.JAM_MACHINE_BLOCK.get().asItem());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
