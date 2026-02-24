package com.bird.jammod.entity;

import com.bird.jammod.block.ModBlocks;
import com.bird.jammod.entity.custom.*;
import com.bird.jammod.JamMod;
import com.bird.jammod.entity.custom.JamBottleBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, JamMod.MODID);

    public static final Supplier<BlockEntityType<JamBottleBlockEntity>> JAM_BOTTLE_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("jam_bottle_block_entity",
            () -> BlockEntityType.Builder.of(JamBottleBlockEntity::new, ModBlocks.JAM_BOTTLE_BLOCK.get())
                    .build(null));
    public static final Supplier<BlockEntityType<AppleJamBlockEntity>> APPLE_JAM_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("apple_jam_block_entity",
            () -> BlockEntityType.Builder.of(AppleJamBlockEntity::new, ModBlocks.APPLE_JAM_BLOCK.get())
                    .build(null));

    public static final Supplier<BlockEntityType<BerryJamBlockEntity>> BERRY_JAM_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("berry_jam_block_entity",
            () -> BlockEntityType.Builder.of(BerryJamBlockEntity::new, ModBlocks.BERRY_JAM_BLOCK.get())
                    .build(null));

    public static final Supplier<BlockEntityType<ChorusJamBlockEntity>> CHORUS_JAM_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("chorus_jam_block_entity",
                    () -> BlockEntityType.Builder.of(ChorusJamBlockEntity::new, ModBlocks.CHORUS_JAM_BLOCK.get())
                            .build(null));

    public static final Supplier<BlockEntityType<LightBerryJamBlockEntity>> LIGHT_BERRY_JAM_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("light_berry_jam_block_entity",
                    () -> BlockEntityType.Builder.of(LightBerryJamBlockEntity::new, ModBlocks.LIGHT_BERRY_JAM_BLOCK.get())
                            .build(null));

    /*金苹果果酱*/
    public static final Supplier<BlockEntityType<GoldenAppleJamBlockEntity>> GOLDEN_APPLE_JAM_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("golden_apple_jam_block_entity",
                    () -> BlockEntityType.Builder.of(GoldenAppleJamBlockEntity::new, ModBlocks.GOLDEN_APPLE_JAM_BLOCK.get())
                            .build(null));

    public static final Supplier<BlockEntityType<EnchantedGoldenAppleBlockEntity>> ENCHANTED_GOLDEN_APPLE_JAM_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("enchanted_golden_apple_block_entity",
                    () -> BlockEntityType.Builder.of(EnchantedGoldenAppleBlockEntity::new, ModBlocks.ENCHANTED_GOLDEN_APPLE_JAM_BLOCK.get())
                            .build(null));

    public static final Supplier<BlockEntityType<MixJamBlockEntity>> MIX_JAM_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("mix_jam_block_entity",
                    () -> BlockEntityType.Builder.of(MixJamBlockEntity::new, ModBlocks.MIX_JAM_BLOCK.get())
                            .build(null));

    public static final Supplier<BlockEntityType<PoppyJamBlockEntity>> POPPY_JAM_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("poppy_jam_block_entity",
                    () -> BlockEntityType.Builder.of(PoppyJamBlockEntity::new, ModBlocks.POPPY_JAM_BLOCK.get())
                            .build(null));

    public static final Supplier<BlockEntityType<DoubleJamBoxBlockEntity>> DOUBLE_JAM_BOX_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("double_jam_box_block_entity",
                    () -> BlockEntityType.Builder.of(DoubleJamBoxBlockEntity::new, ModBlocks.DOUBLE_JAM_BOX_BLOCK.get())
                            .build(null));

    public static final Supplier<BlockEntityType<JamMachineBlockEntity>> JAM_MACHINE_BLOCK_ENTITY =
            BLOCK_ENTITY_TYPES.register("jam_machine_block_entity",
                    () -> BlockEntityType.Builder.of(JamMachineBlockEntity::new, ModBlocks.JAM_MACHINE_BLOCK.get())
                            .build(null));










    public static void register(IEventBus eventBus) {
        BLOCK_ENTITY_TYPES.register(eventBus);
    }
}
