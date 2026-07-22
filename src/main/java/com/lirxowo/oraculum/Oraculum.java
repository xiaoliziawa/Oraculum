package com.lirxowo.oraculum;

import com.lirxowo.oraculum.util.ConfigHelper;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLPaths;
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
    public static final Path MOD_CONFIG_PATH = CONFIG_PATH.resolve(MODID);

    public Oraculum() {
        try {
            Files.createDirectories(MOD_CONFIG_PATH);
        } catch (IOException e) {
            LOGGER.error("Error creating folder: " + MOD_CONFIG_PATH, e);
        }

        ModLoadingContext.get().registerConfig(
                ModConfig.Type.CLIENT,
                OraculumModClientConfig.CONFIG_SPEC,
                MODID + "/" + MODID + ".toml"
        );
        ConfigHelper.loadConfig(OraculumModClientConfig.CONFIG_SPEC, MOD_CONFIG_PATH.resolve(MODID + ".toml"));
    }
}
