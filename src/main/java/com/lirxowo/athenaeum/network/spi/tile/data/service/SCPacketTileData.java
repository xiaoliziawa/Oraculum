package com.lirxowo.athenaeum.network.spi.tile.data.service;

import com.lirxowo.athenaeum.network.spi.packet.CPacketTileEntityBase;
import com.lirxowo.athenaeum.network.spi.packet.IMessage;
import com.lirxowo.athenaeum.network.spi.tile.TileDataContainerBase;
import com.lirxowo.athenaeum.internal.network.tile.TileDataServiceContainer;
import com.lirxowo.athenaeum.internal.network.tile.TileDataServiceLogger;
import com.lirxowo.athenaeum.internal.network.tile.TileDataTracker;
import com.lirxowo.athenaeum.internal.network.tile.client.TileDataServiceClientMonitor;
import io.netty.buffer.Unpooled;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SCPacketTileData
    extends CPacketTileEntityBase<SCPacketTileData> {

  private int serviceId;
  private FriendlyByteBuf buffer;

  @SuppressWarnings("unused")
  public SCPacketTileData() {
    // serialization
  }

  public SCPacketTileData(int serviceId, BlockPos origin, FriendlyByteBuf buffer) {

    super(origin);
    this.serviceId = serviceId;
    this.buffer = buffer;
  }

  @Override
  public SCPacketTileData decode(SCPacketTileData message, FriendlyByteBuf packetBuffer) {

    super.decode(message, packetBuffer);
    message.serviceId = packetBuffer.readInt();
    int size = packetBuffer.readInt();
    message.buffer = new FriendlyByteBuf(Unpooled.buffer(size));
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
  protected IMessage onMessage(SCPacketTileData message, Supplier<NetworkEvent.Context> contextSupplier, BlockEntity tileEntity) {

    if (tileEntity instanceof TileDataContainerBase) {

      ITileDataService dataService = TileDataServiceContainer.find(message.serviceId);

      if (dataService != null) {
        TileDataContainerBase tile = (TileDataContainerBase) tileEntity;
        TileDataTracker tracker = dataService.getTracker(tile);

        if (tracker != null) {

          try {
            tracker.updateClient(message.buffer);
            TileDataServiceClientMonitor.onClientPacketReceived(tracker, message.blockPos, message.buffer.writerIndex());
            contextSupplier.get().setPacketHandled(true);

          } catch (Exception e) {
            TileDataServiceLogger.LOGGER.error("", e);
          }
        }
      }
    }

    return null;
  }
}

