package com.lirxowo.athenaeum.network.spi.packet;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public abstract class CPacketTileEntityBase<Q extends CPacketTileEntityBase>
        extends PacketBlockPosBase<Q> {

    public CPacketTileEntityBase() {
    }

    public CPacketTileEntityBase(BlockPos blockPos) {
        super(blockPos);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public IMessage onMessage(Q message, Supplier<NetworkEvent.Context> contextSupplier) {
        LocalPlayer player = Minecraft.getInstance().player;
        Level level = player.level();

        if (level.isLoaded(message.blockPos)) {
            BlockEntity blockEntity = level.getBlockEntity(message.blockPos);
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
