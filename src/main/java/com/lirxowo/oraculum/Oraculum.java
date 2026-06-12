package com.lirxowo.oraculum;

import com.lirxowo.oraculum.internal.network.packet.PacketService;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(Oraculum.MODID)
public class Oraculum {

    public static final String MODID = "oraculum";

    public Oraculum(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(PacketService::registerAll);
    }
}
