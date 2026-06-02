package com.lirxowo.athenaeum.network.spi.packet;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public abstract class SPacketTileEntityBase<Q extends SPacketTileEntityBase>
        extends PacketBlockPosBase<Q> {

    public SPacketTileEntityBase() {
    }

    public SPacketTileEntityBase(BlockPos blockPos) {
        super(blockPos);
    }

    @Override
    public IMessage onMessage(Q message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        ServerPlayer player = context.getSender();

        if (player != null) {
            BlockEntity blockEntity = player.level().getBlockEntity(message.blockPos);
            return this.onMessage(message, contextSupplier, blockEntity);
        }

        return null;
    }

    protected abstract IMessage onMessage(
            Q message,
            Supplier<NetworkEvent.Context> contextSupplier,
            BlockEntity blockEntity
    );
}
