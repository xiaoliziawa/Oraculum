package com.lirxowo.oraculum.network.spi.tile.data;

import com.google.common.base.Preconditions;
import com.lirxowo.oraculum.network.spi.tile.ITileDataItemStackHandler;
import com.lirxowo.oraculum.util.StackHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

import java.io.IOException;

public class TileDataLargeItemStackHandler<H extends ItemStackHandler & ITileDataItemStackHandler>
        extends TileDataItemStackHandler<H> {

    public TileDataLargeItemStackHandler(H stackHandler) {
        super(stackHandler);
    }

    public TileDataLargeItemStackHandler(H stackHandler, int updateInterval) {
        super(stackHandler, updateInterval);
    }

    @Override
    protected ItemStack readItemStack(FriendlyByteBuf buffer) throws IOException {
        return StackHelper.readLargeItemStack(Preconditions.checkNotNull(buffer.readNbt()));
    }

    @Override
    protected void writeItemStack(FriendlyByteBuf buffer, ItemStack itemStack) {
        buffer.writeNbt(StackHelper.writeLargeItemStack(itemStack, new CompoundTag()));
    }
}
