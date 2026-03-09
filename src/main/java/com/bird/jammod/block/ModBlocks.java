package com.bird.jammod.block;

import com.bird.jammod.JamMod;
import com.bird.jammod.block.custom.*;
import com.bird.jammod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(JamMod.MODID);

    public static final DeferredBlock<Block> JAM_BOTTLE_BLOCK =
            registerBlock("jam_bottle_block", () -> new JamBottleBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .noOcclusion().noLootTable()));
    public static final DeferredBlock<Block> BERRY_JAM_BLOCK =
            registerBlock("berry_jam_block", () -> new BerryJamBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> CHORUS_JAM_BLOCK =
            registerBlock("chorus_jam_block", () -> new ChorusJamBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> LIGHT_BERRY_JAM_BLOCK =
            registerBlock("light_berry_jam_block", () -> new LightBerryJamBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .lightLevel((s -> 15))
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> APPLE_JAM_BLOCK =
            registerBlock("apple_jam_block", () -> new AppleJamBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> GOLDEN_APPLE_JAM_BLOCK =
            registerBlock("golden_apple_jam_block", () -> new GoldenAppleJamBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> ENCHANTED_GOLDEN_APPLE_JAM_BLOCK =
            registerBlock("enchanted_golden_apple_jam_block", () -> new EnchantedGoldenAppleBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> MIX_JAM_BLOCK =
            registerBlock("mix_jam_block", () -> new MixJamBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> POPPY_JAM_BLOCK =
            registerBlock("poppy_jam_block", () -> new PoppyJamBlock(Block.Properties.of()
                    .strength(0.1f)
                    .sound(SoundType.GLASS)
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> DOUBLE_JAM_BOX_BLOCK =
            registerBlock("double_jam_box", () -> new DoubleJamBoxBlock(Block.Properties.of()
                    .strength(4f)
                    .sound(SoundType.WOOD)
                    .lightLevel((s -> 15))
                    .noOcclusion().noLootTable()));

    public static final DeferredBlock<Block> JAM_MACHINE_BLOCK =
            registerBlock("jam_machine_block", () -> new JamMachineBlock(Block.Properties.of()
                    .strength(4f)
                    .sound(SoundType.STONE)
                    .lightLevel((s -> 15))
                    .noOcclusion()));



    private static boolean never(BlockState state, BlockGetter blockGetter, BlockPos pos) {
        return false;
    }





    public static <T extends Block> DeferredBlock<T> registerJamBlock(String name, Supplier<T> block) {
        DeferredBlock<T> blockRegister = BLOCKS.register(name, block);  // 直接接收，无需强制转换
        registerJamBlockItem(name, blockRegister);
        return blockRegister;
    }

    public static <T extends Block> void registerJamBlockItem(String name, DeferredBlock<T> block) {

        ModItems.ITEMS.register(name, () -> {
            Item.Properties properties = new Item.Properties();
            String itemName = name.substring(0, name.length() - 6);
//            System.out.println("blockName:" + itemName);
            /*T blockInstance = block.get();
            BlockState state = blockInstance.defaultBlockState();
            if (block.get() instanceof IJamBlockWithUses jamBlockWithUses) {

            }*/
            Item item = BuiltInRegistries.ITEM.get(ResourceLocation.tryBuild(JamMod.MODID, itemName));
            System.out.println("blockName:" + item.getDefaultInstance());
            properties.durability(4);
            return new BlockItem(block.get(), properties);
        });
    }


    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> blockRegister = BLOCKS.register(name, block);  // 直接接收，无需强制转换
        registerBlockItem(name, blockRegister);
        return blockRegister;
    }

    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
