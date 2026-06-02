package com.lirxowo.athenaeum.network.spi.tile;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public interface ITileDataContainer {

    @OnlyIn(Dist.CLIENT)
    void onTileDataUpdate();
}
