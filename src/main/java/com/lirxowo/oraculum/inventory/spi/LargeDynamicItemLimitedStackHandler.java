package com.lirxowo.oraculum.inventory.spi;

import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;

public class LargeDynamicItemLimitedStackHandler
        extends LargeDynamicStackHandler {

    private final int itemCapacity;

    public LargeDynamicItemLimitedStackHandler(int initialSize, int itemCapacity) {
        super(initialSize);
        this.itemCapacity = itemCapacity;
    }

    @Nonnull
    @Override
    public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
        int remainingCapacity = this.itemCapacity - this.getTotalItemCount();

        if (remainingCapacity <= 0) {
            return stack;
        }

        int stackCount = stack.getCount();

        if (remainingCapacity < stackCount) {
            ItemStack acceptedItems = stack.copy();
            acceptedItems.setCount(remainingCapacity);

            ItemStack rejectedItems = super.insertItem(slot, acceptedItems, simulate);
            ItemStack result = stack.copy();
            result.setCount(stackCount - remainingCapacity + rejectedItems.getCount());
            return result;
        }

        return super.insertItem(slot, stack, simulate);
    }

    @Override
    public ItemStack insertItem(ItemStack stack, boolean simulate) {
        int remainingCapacity = this.itemCapacity - this.getTotalItemCount();

        if (remainingCapacity <= 0) {
            return stack;
        }

        int stackCount = stack.getCount();

        if (remainingCapacity < stackCount) {
            ItemStack acceptedItems = stack.copy();
            acceptedItems.setCount(remainingCapacity);

            ItemStack rejectedItems = super.insertItem(acceptedItems, simulate);
            ItemStack result = stack.copy();
            result.setCount(stackCount - remainingCapacity + rejectedItems.getCount());
            return result;
        }

        return super.insertItem(stack, simulate);
    }
}
