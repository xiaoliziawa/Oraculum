package com.lirxowo.athenaeum.inventory.spi;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

import javax.annotation.Nonnull;
import java.util.function.Predicate;

public class PredicateSlotItemHandler
        extends SlotItemHandler {

    private final Predicate<ItemStack> predicate;

    public PredicateSlotItemHandler(
            Predicate<ItemStack> predicate,
            IItemHandler itemHandler,
            int index,
            int xPosition,
            int yPosition
    ) {
        super(itemHandler, index, xPosition, yPosition);
        this.predicate = predicate;
    }

    @Override
    public boolean mayPlace(@Nonnull ItemStack stack) {
        return this.predicate.test(stack);
    }
}
