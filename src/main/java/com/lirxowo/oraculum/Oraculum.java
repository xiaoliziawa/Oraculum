package com.lirxowo.oraculum;

import com.lirxowo.oraculum.internal.network.packet.PacketService;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLPaths;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Mod(Oraculum.MODID)
public class Oraculum {

    public static final String MODID = "oraculum";
    public static final String MOD_ID = MODID;
    public static final Logger LOGGER = LogManager.getLogger();

    public static final Path CONFIG_PATH = FMLPaths.CONFIGDIR.get();
    public static final Path MOD_CONFIG_PATH = CONFIG_PATH.resolve(MOD_ID);

    public Oraculum(IEventBus modEventBus, ModContainer modContainer) {
        try {
            Files.createDirectories(MOD_CONFIG_PATH);
        } catch (IOException e) {
            LOGGER.error("Error creating folder: {}", MOD_CONFIG_PATH, e);
        }

        modContainer.registerConfig(
                ModConfig.Type.CLIENT,
                OraculumModClientConfig.CONFIG_SPEC,
                MOD_ID + "/" + MOD_ID + ".toml"
        );
        modEventBus.addListener(OraculumModClientConfig::onModConfigEvent);
        modEventBus.addListener(PacketService::registerAll);
    }
}
