package com.bird.jammod.block.custom;

import com.bird.jammod.entity.custom.JamMachineBlockEntity;
import com.bird.jammod.item.ModItems;
import com.bird.jammod.utils.EntityAttributes;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class JamMachineBlock extends BaseEntityBlock implements SimpleWaterloggedBlock {

    public static final MapCodec<JamMachineBlock> CODEC = simpleCodec(JamMachineBlock::new);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public static final double[][] SHAPE = {
            {1, 0, 0, 15, 16, 8},
            {1, 16, 0, 2, 30, 8},
            {14, 16, 0, 15, 30, 8},
            {2, 16, 0, 14, 30, 1},
            {2, 16, 7, 14, 30, 8},
            {2, 22, 1, 14, 23, 5},
            {1, 30, 0, 15, 31, 8}
    };

  /*  // 在方块状态中添加上下部分标记
    public static final EnumProperty<PartType> PART = EnumProperty.create("part", PartType.class);

    public enum PartType {
        BOTTOM, TOP;
    }*/
    public JamMachineBlock(Properties properties) {
        super(properties);
        registerDefaultState(
                defaultBlockState().setValue(FACING, Direction.NORTH).setValue(WATERLOGGED, false)
        );
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {

        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection()).setValue(WATERLOGGED, false);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING).add(WATERLOGGED);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        Direction direction = state.getValue(FACING);
        return switch (direction) {
            case NORTH -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 0);
            case EAST -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 270);
            case SOUTH -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 180);
            case WEST -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 90);

            default -> EntityAttributes.rotateComplexVoxelShape(SHAPE, 0);
        };
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new JamMachineBlockEntity(pos, state);
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        List<ItemStack> drops = super.getDrops(state, params);

        // 可以根据方块实体获取更多信息，例如存储的果酱类型
        return drops;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        if(!level.isClientSide) {
          /*  // 放置下半部分
            level.setBlock(pos, state.setValue(PART, PartType.BOTTOM), 3);

            // 放置上半部分（不包含方块实体）
            BlockPos topPos = pos.above();
            level.setBlock(topPos, state.setValue(PART, PartType.TOP), 3);*/
            JamMachineBlockEntity blockEntity = (JamMachineBlockEntity) level.getBlockEntity(pos);
            if(blockEntity instanceof JamMachineBlockEntity jamMachineBlockEntity) {
                blockEntity.setOwner(placer.getUUID());
            }
        }
        super.setPlacedBy(level, pos, state, placer, stack);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if(!level.isClientSide) {
            JamMachineBlockEntity blockEntity = (JamMachineBlockEntity) level.getBlockEntity(pos);
            if (blockEntity instanceof JamMachineBlockEntity jamMachineBlockEntity) {
                int count = jamMachineBlockEntity.getCount();
                if(stack.getItem().equals(Items.EMERALD)) {
                    if(count < 1024) {
                        List<ItemStack> loot = this.generateLootFromLootTable(level, pos, player);
                        for (ItemStack item : loot) {

                            if(item.is(ModItems.MIX_JAM.get())) {
                                player.displayClientMessage(Component.nullToEmpty("恭喜你出金了"), true);
                                player.addEffect(new MobEffectInstance(MobEffects.LUCK, 6000, 0));
                                level.playSound(null, pos, SoundEvents.PLAYER_LEVELUP, SoundSource.BLOCKS, 1.0f, 1.0f);
                            }
                            player.getInventory().placeItemBackInInventory(item);

                        }
                        jamMachineBlockEntity.addCount();
                        stack.shrink(1);
                        return ItemInteractionResult.SUCCESS;
                    }else {
                        player.displayClientMessage(Component.nullToEmpty("请联系管理员补充库存"), true);
                    }
                }else {
                    takeMoney(state, level, pos, player, hitResult);
                }
            }
        }
        return ItemInteractionResult.FAIL;
    }

    @Override
    public boolean canEntityDestroy(BlockState state, BlockGetter level, BlockPos pos, Entity entity) {
        if(entity instanceof Player) {
            Player player = (Player) entity;
            JamMachineBlockEntity blockEntity = (JamMachineBlockEntity) level.getBlockEntity(pos);
            if (blockEntity instanceof JamMachineBlockEntity jamMachineBlockEntity) {
            /*if(!player.getUUID().toString().equals(jamMachineBlockEntity.getOwner().toString() + '1')) {

            }*/
                return player.getUUID().equals(jamMachineBlockEntity.getOwner()) || player.isCreative();
            }
            return player.isCreative();
        }
        return false;
    }

    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {

        if(!level.isClientSide) {
            boolean canDestroy = canEntityDestroy(state, level, pos, player);
//            player.displayClientMessage(Component.nullToEmpty("canDestroy" + canDestroy), true);
            if (canDestroy) {
                JamMachineBlockEntity blockEntity = (JamMachineBlockEntity) level.getBlockEntity(pos);
                if(blockEntity instanceof JamMachineBlockEntity jamMachineBlockEntity) {
                    int count = jamMachineBlockEntity.getCount();
                    player.getInventory().placeItemBackInInventory(new ItemStack(Items.EMERALD, count));
                }
                return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
            }else {
                player.displayClientMessage(Component.nullToEmpty("你没有权限破坏该机器"), true);
                return false;
            }
        }
        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }

    protected void takeMoney(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if(!level.isClientSide) {
            JamMachineBlockEntity blockEntity = (JamMachineBlockEntity) level.getBlockEntity(pos);
            if(blockEntity instanceof JamMachineBlockEntity jamMachineBlockEntity) {
                UUID owner = jamMachineBlockEntity.getOwner();
        /*        player.sendSystemMessage(Component.translatable("方块拥有者：" + owner));
                player.sendSystemMessage(Component.translatable("方块数量：" + player.getUUID()));*/
                if(owner.equals(player.getUUID()) && player.isShiftKeyDown()) {
                    int count = jamMachineBlockEntity.getCount();
                    if(count > 0) {
                        player.getInventory().placeItemBackInInventory(new ItemStack(Items.EMERALD, count));
                        jamMachineBlockEntity.resetCount();
                    }else {
                        player.displayClientMessage(Component.nullToEmpty("没有可取的余额"), true);
                    }
                }
            }
        }

    }

    private List<ItemStack> generateLootFromLootTable(Level level, BlockPos pos, Player player) {
        if(!level.isClientSide) {
            // 获取方块的战利品表
            ResourceLocation lootTableLocation = ResourceLocation.fromNamespaceAndPath("jammod", "jam/jam_machine");
            ResourceKey<LootTable> lootTableKey = ResourceKey.create(Registries.LOOT_TABLE, lootTableLocation);
            if (lootTableLocation != null && !lootTableLocation.equals(BuiltInLootTables.EMPTY)) {
                ServerLevel serverLevel = (ServerLevel) level;
                LootTable lootTable = serverLevel.getServer().reloadableRegistries().getLootTable(lootTableKey);

                LootParams lootparams = new LootParams.Builder(serverLevel)
                        .withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
                        .withParameter(LootContextParams.THIS_ENTITY, player)
                        .create(LootContextParamSets.CHEST);


                List<ItemStack> lootItems = lootTable.getRandomItems(lootparams);
                return lootItems;
            }
        }
        return new ArrayList<>();
    }
}
