package com.lirxowo.athenaeum.network.api;

import com.lirxowo.athenaeum.network.spi.packet.IPacketService;
import com.lirxowo.athenaeum.internal.network.packet.PacketService;
import com.lirxowo.athenaeum.network.spi.tile.data.service.ITileDataService;
import com.lirxowo.athenaeum.internal.network.tile.TileDataServiceContainer;
import net.minecraft.resources.ResourceLocation;

public final class NetworkAPI {

  public static IPacketService createPacketService(String modId, String channelName, String protocolVersion) {

    return PacketService.create(modId, channelName, protocolVersion);
  }

  public static ITileDataService createTileDataService(String modId, String serviceName, IPacketService packetService) {

    return TileDataServiceContainer.register(ResourceLocation.fromNamespaceAndPath(modId, serviceName), packetService);
  }
}
