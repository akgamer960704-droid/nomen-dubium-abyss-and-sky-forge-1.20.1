package dev.xylonity.nomendubium.common.item.fossil;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class FossilItem extends Item {
    public FossilItem(Properties properties) { super(properties); }
    public ItemStack createStack(String part) { return ItemStack.EMPTY; }
    public static String getPart(ItemStack stack) { return null; }
}
