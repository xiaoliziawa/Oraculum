package com.lirxowo.athenaeum.inventory.spi;

import com.lirxowo.athenaeum.util.StackHelper;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;

public class LargeItemStackHandler
        extends ItemStackHandler {

    public LargeItemStackHandler() {
    }

    public LargeItemStackHandler(int size) {
        super(size);
    }

    public LargeItemStackHandler(NonNullList<ItemStack> stacks) {
        super(stacks);
    }

    @Override
    public CompoundTag serializeNBT() {
        ListTag nbtTagList = new ListTag();

        for (int i = 0; i < this.stacks.size(); i++) {
            if (!this.stacks.get(i).isEmpty()) {
                CompoundTag itemTag = new CompoundTag();
                itemTag.putInt("Slot", i);
                StackHelper.writeLargeItemStack(this.stacks.get(i), itemTag);
                nbtTagList.add(itemTag);
            }
        }

        CompoundTag nbt = new CompoundTag();
        nbt.put("Items", nbtTagList);
        nbt.putInt("Size", this.stacks.size());
        return nbt;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        setSize(tag.contains("Size", Tag.TAG_INT) ? tag.getInt("Size") : this.stacks.size());
        ListTag tagList = tag.getList("Items", Tag.TAG_COMPOUND);

        for (int i = 0; i < tagList.size(); i++) {
            CompoundTag itemTags = tagList.getCompound(i);
            int slot = itemTags.getInt("Slot");

            if (slot >= 0 && slot < this.stacks.size()) {
                this.stacks.set(slot, StackHelper.readLargeItemStack(itemTags));
            }
        }
        this.onLoad();
    }
}
