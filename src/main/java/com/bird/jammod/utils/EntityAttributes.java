package com.bird.jammod.utils;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Arrays;

public class EntityAttributes {
    record Item(Holder<Attribute> attr, Double defaultValue, Double min, Double max) {}

    static Item[] items = {
            new Item(Attributes.SCALE, 1.0, 0.0625, 16.0),
            new Item(Attributes.ENTITY_INTERACTION_RANGE, 3.0, 3.0, 64.0),
            new Item(Attributes.BLOCK_INTERACTION_RANGE, 4.5, 4.5, 64.0),
            new Item(Attributes.MAX_HEALTH, 20.0, 12.0, 60.0),
            new Item(Attributes.GRAVITY, 0.08, 0.04, 1.0),
            new Item(Attributes.STEP_HEIGHT, 0.6, 0.6, 10.0),
            new Item(Attributes.ATTACK_DAMAGE, 2.0, 2.0, 2048.0),
            new Item(Attributes.ATTACK_KNOCKBACK, 0.0, 0.0, 5.0),
            new Item(Attributes.JUMP_STRENGTH, 0.42, 0.42, 16.40625),
            new Item(Attributes.FALL_DAMAGE_MULTIPLIER, 1.0, 0.0, 1.0),
            new Item(Attributes.FOLLOW_RANGE, 32.0, 0.0, 512.0)


    };

    /**
     * 设置玩家基础属性
     * */
    public static void setPlayerAttribute(LivingEntity player, Holder<Attribute> attr, boolean isAdd, double step) {
        step = Double.isNaN(step) ? 1.0 : step;
        AttributeInstance attribute = player.getAttribute(attr);
        double baseValue = 0;
        double min = getBounderValue(attr, 1);
        double max = getBounderValue(attr, 2);
        if (attribute != null) {
            baseValue = attribute.getBaseValue();
//            player.sendSystemMessage(Component.translatable("base: " + attribute.getBaseValue() + " : " + baseValue * step));

            if(isAdd) {
                attribute.setBaseValue(step + baseValue);
            }else {
                attribute.setBaseValue(step * baseValue);
            }
            setBounderValue(attribute, min, max);
//            player.sendSystemMessage(Component.translatable( attr + "total: " + attribute.getBaseValue()));
        }
    }

    /**
     * 重置玩家基础属性
     * */
    public static void resetPlayerAttribute(LivingEntity player, Holder<Attribute> attr) {
        AttributeInstance attribute = player.getAttribute(attr);
        double val = getBounderValue(attr, 0);
        if (attribute != null) {
            attribute.setBaseValue(val);
        }
//        player.sendSystemMessage(Component.translatable( "reset: " + attribute.getBaseValue()));
    }

    //获取边界值
    /**
     * 获取属性边界值
     * */
    public static double getBounderValue(Holder<Attribute> attr, int type) {
        double val = 0.0;
        double min = 0.0;
        double max = 0.0;
        double defaultValue = 0.0;
        for(Item item : items) {
            if(item.attr == attr) {
                min = item.min;
                max = item.max;
                defaultValue = item.defaultValue;
            }
        }
        if(type == 0) {
            val = defaultValue;
        }else if(type == 1){
            val = min;
        }else {
            val = max;
        }

        return val;
    }

    /**
     * 设置属性边界值
     * */
    public static void setBounderValue(AttributeInstance attribute, Double min, Double max) {
        if(attribute.getBaseValue() > max) {
            attribute.setBaseValue(max);
        }else if(attribute.getBaseValue() < min) {
            attribute.setBaseValue(min);
        }
    }

    /**
     * 碰撞箱旋转方法
     * */
    public static VoxelShape rotateComplexVoxelShape(double[][] shape, int angle) {
        int tempAngle = ((angle % 360) + 360) % 360;
        double[][] rotatedBoxes = shape.clone();

        int rotations = (tempAngle / 90) % 4;
        for(int i = 0; i < rotations; i++) {
            rotatedBoxes = rotateBoxes90Once(rotatedBoxes);
        }

        // 重新构建VoxelShape
//        VoxelShape[] shapes = new VoxelShape[rotatedBoxes.length];
        VoxelShape[] shapes = new VoxelShape[rotatedBoxes.length];
        for (int i = 0; i < rotatedBoxes.length; i++) {
            shapes[i] = Block.box(
                    rotatedBoxes[i][0], rotatedBoxes[i][1], rotatedBoxes[i][2],
                    rotatedBoxes[i][3], rotatedBoxes[i][4], rotatedBoxes[i][5]
            );
        }



        return Shapes.or(shapes[0], Arrays.copyOfRange(shapes, 1, shapes.length));
    }

    /**
     * 将box数组旋转90度一次
     */
    private static double[][] rotateBoxes90Once(double[][] boxes) {
        double[][] rotated = new double[boxes.length][6];

        for (int i = 0; i < boxes.length; i++) {
            double minX = boxes[i][0], minY = boxes[i][1], minZ = boxes[i][2];
            double maxX = boxes[i][3], maxY = boxes[i][4], maxZ = boxes[i][5];

            // 90度顺时针旋转：x_new = z, z_new = 15 - x
            rotated[i][0] = minZ;      // new minX = old minZ
            rotated[i][1] = minY;      // new minY = old minY
            rotated[i][2] = 16.0 - maxX; // new minZ = 15 - old maxX
            rotated[i][3] = maxZ;      // new maxX = old maxZ
            rotated[i][4] = maxY;      // new maxY = old maxY
            rotated[i][5] = 16.0 - minX; // new maxZ = 15 - old minX
        }

        return rotated;
    }
}
