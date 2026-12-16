package com.wizardg.funcconnected.block.entity;

import com.buuz135.functionalstorage.item.FSAttachments;
import com.buuz135.functionalstorage.util.CustomFramedDrawerModelData;
import com.wizardg.funcconnected.block.ModBlocks;
import java.util.HashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.model.data.ModelData;
import org.jspecify.annotations.Nullable;

// Holds the framed look, stored the same way framed drawers store theirs
public class FramedTrimBlockEntity extends BlockEntity {
    private CompoundTag style = new CompoundTag();
    private @Nullable CustomFramedDrawerModelData design;

    public FramedTrimBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.FRAMED_TRIM_BE.get(), pos, state);
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter components) {
        super.applyImplicitComponents(components);
        CompoundTag tag = components.get(FSAttachments.STYLE.get());
        style = tag == null ? new CompoundTag() : tag.copy();
        design = null;
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);
        if (!style.isEmpty()) components.set(FSAttachments.STYLE.get(), style.copy());
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("Style", CompoundTag.CODEC, style);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        style = input.read("Style", CompoundTag.CODEC).orElseGet(CompoundTag::new);
        design = null;

        // A synced look needs the chunk to redraw with it
        if (level != null && level.isClientSide()) {
            requestModelDataUpdate();
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_IMMEDIATE);
        }
    }

    @Override
    public ModelData getModelData() {
        if (design == null && level != null) {
            design = new CustomFramedDrawerModelData(new HashMap<>());
            design.deserializeNBT(level.registryAccess(), style);
        }

        return ModelData.of(CustomFramedDrawerModelData.MODEL_PROPERTY, design);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveCustomOnly(registries);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
