package com.lirxowo.oraculum.network.spi.tile;

import com.lirxowo.oraculum.inventory.spi.IObservableEnergyStorage;
import net.minecraft.nbt.Tag;
import net.minecraftforge.common.util.INBTSerializable;

public interface ITileDataEnergyStorage
        extends IObservableEnergyStorage, INBTSerializable<Tag> {
}
