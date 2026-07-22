package com.lirxowo.oraculum.network.spi.tile.data;

import com.google.common.base.Preconditions;
import com.lirxowo.oraculum.network.spi.tile.ITileDataEnergyStorage;
import com.lirxowo.oraculum.network.spi.tile.TileDataBase;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.energy.IEnergyStorage;

import java.io.IOException;

public class TileDataEnergyStorage<T extends IEnergyStorage & ITileDataEnergyStorage>
        extends TileDataBase {

    private static final String ENERGY_DATA_TAG = "EnergyData";

    private final T energyStorage;

    public TileDataEnergyStorage(T energyStorage) {
        this(energyStorage, 1);
    }

    public TileDataEnergyStorage(T energyStorage, int updateInterval) {
        super(updateInterval);
        this.energyStorage = energyStorage;
        this.energyStorage.addObserver((handler, amount) -> this.setDirty(true));
        this.setDirty(true);
    }

    public IEnergyStorage getEnergyStorage() {
        return this.energyStorage;
    }

    @Override
    public void read(FriendlyByteBuf buffer) throws IOException {
        CompoundTag wrapper = Preconditions.checkNotNull(buffer.readNbt());
        Tag energyData = Preconditions.checkNotNull(wrapper.get(ENERGY_DATA_TAG));
        this.energyStorage.deserializeNBT(energyData);
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        CompoundTag wrapper = new CompoundTag();
        wrapper.put(ENERGY_DATA_TAG, this.energyStorage.serializeNBT());
        buffer.writeNbt(wrapper);
    }
}
