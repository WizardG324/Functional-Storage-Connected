package com.wizardg.funcconnected.block;

import com.buuz135.functionalstorage.util.DrawerWoodType;
import com.wizardg.funcconnected.block.entity.FramedTrimBlockEntity;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.wizardg.funcconnected.FunctionalStorageConnected.MODID;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MODID);

    private ModBlocks() {}

    // One trim per drawer wood, framed drawers get FRAMED_TRIM instead
    public static final Map<DrawerWoodType, DeferredBlock<TrimBlock>> TRIMS = new EnumMap<>(DrawerWoodType.class);

    static {
        for (DrawerWoodType type : DrawerWoodType.values()) {
            if (type == DrawerWoodType.FRAMED) continue;

            Block planks = type.getPlanks();
            TRIMS.put(type, BLOCKS.registerBlock(type.getName() + "_trim", TrimBlock::new,
                    BlockBehaviour.Properties.of().mapColor(planks.defaultMapColor()).strength(2.0f).sound(planks.defaultBlockState().getSoundType())));
        }
    }

    // Not occluding, since a framed look can be see-through like glass
    public static final DeferredBlock<FramedTrimBlock> FRAMED_TRIM = BLOCKS.registerBlock("framed_trim", FramedTrimBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0f).sound(SoundType.WOOD).noOcclusion());

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FramedTrimBlockEntity>> FRAMED_TRIM_BE =
            BLOCK_ENTITIES.register("framed_trim", () -> BlockEntityType.Builder.of(FramedTrimBlockEntity::new, FRAMED_TRIM.get()).build(null));
}
