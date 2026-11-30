package dev.xylonity.nomendubium;

import net.minecraft.resources.ResourceLocation;

public class NomenDubium {
    public static final String MOD_ID = "nomendubium";
    public static ResourceLocation of(final String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
