package com.abysssky.nomendubiumaddon.common;

import org.jetbrains.annotations.Nullable;

public interface AddonChimera {
    @Nullable AddonPartType ndAbyssSky$getAddonBody();
    void ndAbyssSky$setAddonBody(@Nullable AddonPartType part);

    @Nullable AddonPartType ndAbyssSky$getAddonHead();
    void ndAbyssSky$setAddonHead(@Nullable AddonPartType part);

    @Nullable AddonPartType ndAbyssSky$getAddonTail();
    void ndAbyssSky$setAddonTail(@Nullable AddonPartType part);

    boolean ndAbyssSky$hasAnyAddonPart();

    float ndAbyssSky$getAddonAttackProgress(float partialTick);

    float ndAbyssSky$getFlightAnimation(float partialTick);

    float ndAbyssSky$getSwimAnimation(float partialTick);
}
