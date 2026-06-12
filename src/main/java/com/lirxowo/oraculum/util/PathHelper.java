package com.lirxowo.oraculum.util;

import net.neoforged.fml.loading.FMLConfig;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;

public final class PathHelper {

    public static Path getModConfigPath(String modId) {
        Path gamePath = FMLPaths.GAMEDIR.get();
        Path configPath = gamePath.resolve(FMLConfig.defaultConfigPath());
        return configPath.resolve(modId);
    }

    private PathHelper() {
    }
}
