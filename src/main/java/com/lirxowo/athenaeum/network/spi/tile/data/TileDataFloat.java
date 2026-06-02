package com.lirxowo.athenaeum.network.spi.tile.data;

import com.lirxowo.athenaeum.network.spi.tile.TileDataBase;
import com.lirxowo.athenaeum.util.MathConstants;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.Mth;

public class TileDataFloat
        extends TileDataBase {

    private float value;

    public TileDataFloat(float initialValue) {
        this(initialValue, 1);
    }

    public TileDataFloat(float initialValue, int updateInterval) {
        super(updateInterval);
        this.set(initialValue);
    }

    public void set(float value) {
        if (Mth.abs(value - this.value) > MathConstants.FLT_EPSILON) {
            this.value = value;
            this.setDirty(true);
        }
    }

    public float get() {
        return this.value;
    }

    public float add(float value) {
        this.set(this.value + value);
        return this.value;
    }

    @Override
    public void read(FriendlyByteBuf buffer) {
        this.value = buffer.readFloat();
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.writeFloat(this.value);
    }
}
