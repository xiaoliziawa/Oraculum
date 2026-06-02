package com.lirxowo.athenaeum.internal.network.tile;

import com.lirxowo.athenaeum.Athenaeum;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class TileDataServiceLogger {

  public static final Logger LOGGER = LogManager.getLogger(Athenaeum.MODID + "." + TileDataService.class.getSimpleName());

  private TileDataServiceLogger() {
    //
  }
}
