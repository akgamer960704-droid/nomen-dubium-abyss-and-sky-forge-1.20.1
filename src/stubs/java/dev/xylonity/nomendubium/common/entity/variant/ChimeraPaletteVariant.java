package dev.xylonity.nomendubium.common.entity.variant;

import java.util.Locale;
import net.minecraft.util.RandomSource;

public enum ChimeraPaletteVariant {
    NORMAL, JUNGLE, GRASSLAND, DESERT, OCEANIC, SNIFFISH, TUNDRA, TROPICAL,
    DRYLANDS, PERMAFROST, VOLCANIC, SUNSET, ABYSSAL, AMBER, COPAL, JASPER,
    QUARTZ, AGATE, OPALINE, OBSIDIAN;

    public static ChimeraPaletteVariant index(int index) { return values()[0]; }
    public static ChimeraPaletteVariant random(RandomSource random) { return NORMAL; }
    public int index() { return ordinal(); }
    public String parsedName() { return name().toLowerCase(Locale.ROOT); }
}
