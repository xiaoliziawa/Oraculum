package com.lirxowo.oraculum.internal.network.tile;

import com.lirxowo.oraculum.Oraculum;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class TileDataServiceLogger {

  public static final Logger LOGGER = LogManager.getLogger(Oraculum.MODID + "." + TileDataService.class.getSimpleName());

  private TileDataServiceLogger() {
    //
  }
}
