package com.bird.jammod.entity.custom;

import com.bird.jammod.entity.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.UUID;

public class JamMachineBlockEntity extends BlockEntity {

    private int count = 0;
    private UUID owner;
    public JamMachineBlockEntity(BlockPos pos, BlockState blockState) {
        super(ModBlockEntities.JAM_MACHINE_BLOCK_ENTITY.get(), pos, blockState);
    }

    public int getCount() {
        return count;
    }

    public int addCount() {
        this.count++;
        setChanged();
        return count;
    }

    public void resetCount() {
        this.count = 0;
        setChanged();
    }

    public UUID getOwner() {
        return owner;
    }

    public void setOwner(UUID uId) {
        this.owner = uId;
        setChanged();
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        this.count = tag.getInt("count");
        if(tag.hasUUID("owner")) {
            this.owner = tag.getUUID("owner");
        }else {
            this.owner = null;
        }
        super.loadAdditional(tag, registries);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("count", count);
        if (this.owner != null) {
            tag.putUUID("owner", this.owner);
        }
    }
}
