package com.abysssky.nomendubiumaddon;

import com.abysssky.nomendubiumaddon.registry.AddonCreativeTabs;
import com.abysssky.nomendubiumaddon.registry.AddonItems;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(NomenDubiumAbyssSky.MOD_ID)
public final class NomenDubiumAbyssSky {

    public static final String MOD_ID = "nd_abyss_sky";
    public static final Logger LOGGER = LoggerFactory.getLogger("Nomen Dubium: Abyss & Sky");

    public NomenDubiumAbyssSky() {
        final IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        AddonItems.ITEMS.register(modEventBus);
        AddonCreativeTabs.CREATIVE_TABS.register(modEventBus);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
