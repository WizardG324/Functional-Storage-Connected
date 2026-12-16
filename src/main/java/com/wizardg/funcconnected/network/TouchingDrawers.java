package com.wizardg.funcconnected.network;

import com.buuz135.functionalstorage.block.tile.ControllableDrawerTile;
import com.buuz135.functionalstorage.block.tile.FluidDrawerTile;
import com.buuz135.functionalstorage.block.tile.ItemControllableDrawerTile;
import com.buuz135.functionalstorage.block.tile.StorageControllerTile;
import com.wizardg.funcconnected.block.TrimBlock;
import com.wizardg.funcconnected.item.ModItems;
import com.wizardg.funcconnected.mixin.ControllableDrawerTileAccessor;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

// Drawers join a controller's network by touching it, a drawer that already does, or trims leading to either
public final class TouchingDrawers {
    private TouchingDrawers() {}

    // Every loaded drawer reachable from the controller through touching drawers and trims
    public static Set<Long> find(Level level, BlockPos controller) {
        Set<Long> found = new LinkedHashSet<>();
        Set<BlockPos> seen = new HashSet<>();
        Deque<BlockPos> queue = new ArrayDeque<>();
        seen.add(controller);
        queue.add(controller);

        while (!queue.isEmpty()) {
            BlockPos pos = queue.poll();
            for (Direction direction : Direction.values()) {
                BlockPos next = pos.relative(direction);
                if (!seen.add(next) || !level.isLoaded(next)) continue;

                if (level.getBlockState(next).getBlock() instanceof TrimBlock) {
                    queue.add(next);
                } else if (joins(level, next, controller)) {
                    found.add(next.asLong());
                    queue.add(next);
                }
            }
        }

        return found;
    }

    // A drawer or extension that isn't already part of another controller's network
    private static boolean joins(Level level, BlockPos pos, BlockPos controller) {
        // A drawer being broken still has its block entity for a moment, but not its block
        if (!level.getBlockState(pos).hasBlockEntity()) return false;

        BlockEntity entity = level.getBlockEntity(pos);
        if (entity instanceof StorageControllerTile || !(entity instanceof ItemControllableDrawerTile || entity instanceof FluidDrawerTile)) return false;

        BlockPos owner = ((ControllableDrawerTile<?>) entity).getControllerPos();
        if (owner == null || owner.equals(controller)) return true;

        // An owner that's unloaded keeps its drawers, one that's gone gives them up
        return level.isLoaded(owner) && !(level.getBlockEntity(owner) instanceof StorageControllerTile);
    }

    // The controller's drawer list starts without a level, which would skip the touching scan
    public static void refresh(StorageControllerTile<?> controller) {
        controller.getConnectedDrawers().setLevel(controller.getLevel());
        controller.getConnectedDrawers().rebuild();
        controller.setChanged();
        controller.markForUpdate();
    }

    public static boolean hasWireless(StorageControllerTile<?> controller) {
        for (int i = 0; i < controller.getStorageUpgrades().getSlots(); i++) {
            if (controller.getStorageUpgrades().getStackInSlot(i).is(ModItems.WIRELESS_UPGRADE.get())) return true;
        }

        return false;
    }

    // Points the drawer at its controller without the remove-from-old-controller step setControllerPos does
    public static void claim(Level level, BlockPos pos, BlockPos controller) {
        if (level.getBlockEntity(pos) instanceof ControllableDrawerTile<?> drawer && !controller.equals(drawer.getControllerPos())) {
            ((ControllableDrawerTileAccessor) drawer).funcConnected$setControllerPos(controller);
            drawer.setChanged();
            drawer.markForUpdate();
        }
    }

    public static void release(Level level, BlockPos pos, BlockPos controller) {
        if (level.isLoaded(pos) && level.getBlockEntity(pos) instanceof ControllableDrawerTile<?> drawer && controller.equals(drawer.getControllerPos())) {
            drawer.clearControllerPos();
            drawer.setChanged();
            drawer.markForUpdate();
        }
    }

    // Every controller whose network touches this spot, directly or along trims
    public static Set<StorageControllerTile<?>> controllersNear(Level level, BlockPos start) {
        Set<StorageControllerTile<?>> controllers = new LinkedHashSet<>();
        Set<BlockPos> seen = new HashSet<>();
        Deque<BlockPos> queue = new ArrayDeque<>();
        seen.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            BlockPos pos = queue.poll();
            for (Direction direction : Direction.values()) {
                BlockPos next = pos.relative(direction);
                if (!seen.add(next) || !level.isLoaded(next)) continue;

                if (level.getBlockState(next).getBlock() instanceof TrimBlock) {
                    queue.add(next);
                    continue;
                }

                BlockEntity entity = level.getBlockEntity(next);
                if (entity instanceof StorageControllerTile<?> controller) {
                    controllers.add(controller);
                    continue;
                }

                BlockPos owner = entity instanceof ControllableDrawerTile<?> drawer ? drawer.getControllerPos() : null;
                if (owner != null && level.isLoaded(owner) && level.getBlockEntity(owner) instanceof StorageControllerTile<?> controller) controllers.add(controller);
            }
        }

        return controllers;
    }

    public static void refreshNear(Level level, BlockPos pos) {
        controllersNear(level, pos).forEach(TouchingDrawers::refresh);
    }
}
