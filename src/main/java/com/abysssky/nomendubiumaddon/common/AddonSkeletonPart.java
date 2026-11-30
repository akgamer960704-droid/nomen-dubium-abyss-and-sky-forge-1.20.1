package com.abysssky.nomendubiumaddon.common;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public interface AddonSkeletonPart {
    @Nullable AddonPartType ndAbyssSky$getAddonPart();
    void ndAbyssSky$setAddonPart(@Nullable AddonPartType part);
    boolean ndAbyssSky$hasAddonPart();

    boolean ndAbyssSky$isReviving();
    boolean ndAbyssSky$attachOrReplaceAddon(Player player, ItemStack heldItem, AddonPartType newPart);
    void ndAbyssSky$returnFossilToPlayer(@Nullable Player player);
    void ndAbyssSky$playPlaceSound();
}
