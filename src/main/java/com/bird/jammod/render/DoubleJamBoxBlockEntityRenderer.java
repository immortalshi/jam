package com.bird.jammod.render;

import com.bird.jammod.entity.custom.DoubleJamBoxBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import static com.bird.jammod.block.custom.JamBlock.USES;

public class DoubleJamBoxBlockEntityRenderer implements BlockEntityRenderer<DoubleJamBoxBlockEntity> {

    // 槽位坐标定义 - 相对于方块中心的位置
    private static final double[][] SLOT_POSITIONS = {
            {-0.375, -0.09, -0.15}, // 槽位 0
            {-0.125, -0.09, -0.15}, // 槽位 1
            {0.125, -0.09, -0.15},  // 槽位 2
            {0.375, -0.09, -0.15},  // 槽位 3
            {-0.375, 0.03, 0.15},  // 槽位 4
            {-0.125, 0.03, 0.15},  // 槽位 5
            {0.125, 0.03, 0.15},   // 槽位 6
            {0.375, 0.03, 0.15}    // 槽位 7
    };

    public DoubleJamBoxBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(DoubleJamBoxBlockEntity blockEntity, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {

        Level level = blockEntity.getLevel();
        if (level == null) return;

        // 获取方块朝向
        Direction facing = blockEntity.getBlockState().getValue(com.bird.jammod.block.custom.DoubleJamBoxBlock.FACING);

        // 设置渲染位置偏移
        poseStack.pushPose();
        poseStack.translate(0.5, 0.375, 0.5); // 移动到方块中心

        // 根据方块朝向旋转
        switch (facing) {
            case NORTH -> poseStack.mulPose(Axis.YP.rotationDegrees(180));
            case EAST -> poseStack.mulPose(Axis.YP.rotationDegrees(90));
            case WEST -> poseStack.mulPose(Axis.YP.rotationDegrees(-90));
            case SOUTH -> poseStack.mulPose(Axis.YP.rotationDegrees(0));
        }

        // 渲染每个果酱槽位
        for (int i = 0; i < 8; i++) {
            renderItemInSlot(blockEntity, i, poseStack, buffer, packedLight, packedOverlay);
        }

        poseStack.popPose();
    }

    private void renderItemInSlot(DoubleJamBoxBlockEntity blockEntity, int slot,
                                  PoseStack poseStack, MultiBufferSource buffer,
                                  int packedLight, int packedOverlay) {

        ItemStack stack = transformBlock(blockEntity.getJamSlot(slot)).getBlock().asItem().getDefaultInstance();
        if (stack.isEmpty()) return;

        // 获取槽位坐标
        double[] position = SLOT_POSITIONS[slot];

        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        BakedModel model = itemRenderer.getModel(stack, blockEntity.getLevel(), null, 0);

        poseStack.pushPose();
        poseStack.translate(position[0], position[1], position[2]);
        poseStack.scale(0.5f, 0.5f, 0.5f);

        // 使用固定渲染模式，避免光照干扰
        itemRenderer.render(stack, ItemDisplayContext.GROUND, false,
                poseStack, buffer, getLightLevel(blockEntity.getLevel(), blockEntity.getBlockPos()),
                packedOverlay, model);
        poseStack.popPose();
    }

    private int getLightLevel(Level level, net.minecraft.core.BlockPos pos) {
        int skyLight = level.getBrightness(LightLayer.SKY, pos);
        int blockLight = level.getBrightness(LightLayer.BLOCK, pos);
        return LightTexture.pack(skyLight, blockLight);
    }

    private BlockState transformBlock(ItemStack stack) {
        String block = stack.getItem() + "_block";
        Item item = BuiltInRegistries.ITEM.get(ResourceLocation.tryBuild(block.split(":")[0], block.split(":")[1]));
        if (item instanceof BlockItem blockItem) {
            BlockState defaultState = blockItem.getBlock().defaultBlockState();

            if (defaultState.hasProperty(USES)) {
                return defaultState.setValue(USES, 4 - stack.getDamageValue());
            }else {
                return blockItem.getBlock().defaultBlockState();
            }
        }
        return Blocks.AIR.defaultBlockState();
    }
}
