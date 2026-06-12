package com.lirxowo.oraculum.network.spi.tile.data.service;

import com.lirxowo.oraculum.network.spi.packet.CPacketTileEntityBase;
import com.lirxowo.oraculum.network.spi.packet.IMessage;
import com.lirxowo.oraculum.network.spi.tile.TileDataContainerBase;
import com.lirxowo.oraculum.internal.network.tile.TileDataServiceContainer;
import com.lirxowo.oraculum.internal.network.tile.TileDataServiceLogger;
import com.lirxowo.oraculum.internal.network.tile.TileDataTracker;
import com.lirxowo.oraculum.internal.network.tile.client.TileDataServiceClientMonitor;
import io.netty.buffer.Unpooled;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public class SCPacketTileData
        extends CPacketTileEntityBase<SCPacketTileData> {

    private int serviceId;
    private RegistryFriendlyByteBuf buffer;

    @SuppressWarnings("unused")
    public SCPacketTileData() {
        // serialization
    }

    public SCPacketTileData(int serviceId, BlockPos origin, FriendlyByteBuf buffer) {

        super(origin);
        this.serviceId = serviceId;
        this.buffer = (RegistryFriendlyByteBuf) buffer;
    }

    @Override
    public SCPacketTileData decode(SCPacketTileData message, FriendlyByteBuf packetBuffer) {

        super.decode(message, packetBuffer);
        RegistryFriendlyByteBuf registryBuffer = (RegistryFriendlyByteBuf) packetBuffer;
        message.serviceId = packetBuffer.readInt();
        int size = packetBuffer.readInt();
        message.buffer = new RegistryFriendlyByteBuf(Unpooled.buffer(size), registryBuffer.registryAccess());
        packetBuffer.readBytes(message.buffer, size);
        return message;
    }

    @Override
    public void encode(SCPacketTileData message, FriendlyByteBuf packetBuffer) {

        super.encode(message, packetBuffer);
        packetBuffer.writeInt(message.serviceId);
        packetBuffer.writeInt(message.buffer.writerIndex());
        packetBuffer.writeBytes(message.buffer);
    }

    @Override
    protected IMessage onMessage(SCPacketTileData message, IPayloadContext context, BlockEntity tileEntity) {

        if (tileEntity instanceof TileDataContainerBase) {

            ITileDataService dataService = TileDataServiceContainer.find(message.serviceId);

            if (dataService != null) {
                TileDataContainerBase tile = (TileDataContainerBase) tileEntity;
                TileDataTracker tracker = dataService.getTracker(tile);

                if (tracker != null) {

                    try {
                        tracker.updateClient(message.buffer);
                        TileDataServiceClientMonitor.onClientPacketReceived(tracker, message.blockPos, message.buffer.writerIndex());

                    } catch (Exception e) {
                        TileDataServiceLogger.LOGGER.error("", e);
                    }
                }
            }
        }

        return null;
    }
}
