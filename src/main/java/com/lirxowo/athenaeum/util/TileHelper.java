package com.lirxowo.athenaeum.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class TileHelper {

    public static void notifyBlockUpdate(BlockEntity blockEntity) {
        blockEntity.setChanged();
        Level level = blockEntity.getLevel();

        if (level != null && !level.isClientSide) {
            BlockState blockState = level.getBlockState(blockEntity.getBlockPos());
            level.sendBlockUpdated(blockEntity.getBlockPos(), blockState, blockState, 3);
        }
    }

    private TileHelper() {
    }
}
