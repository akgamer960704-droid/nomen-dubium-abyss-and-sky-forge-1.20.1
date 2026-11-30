package dev.xylonity.nomendubium.common.item.fossil.util;

import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;

public enum FossilCategory {
    BODY, HEAD, TAIL, BACK, MISC;
    public ItemStack randomResult(RandomSource random) { return ItemStack.EMPTY; }
}
