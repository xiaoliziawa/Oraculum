package com.lirxowo.athenaeum.inventory.spi;

public class LargeDynamicItemLimitedStackHandler
        extends DynamicItemLimitedStackHandler {

    public LargeDynamicItemLimitedStackHandler(int initialSize, int itemCapacity) {
        super(initialSize, itemCapacity);
    }
}
