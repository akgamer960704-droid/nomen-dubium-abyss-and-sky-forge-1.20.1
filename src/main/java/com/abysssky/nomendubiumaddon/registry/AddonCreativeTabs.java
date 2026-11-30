package com.abysssky.nomendubiumaddon.registry;

import com.abysssky.nomendubiumaddon.NomenDubiumAbyssSky;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class AddonCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NomenDubiumAbyssSky.MOD_ID);

    public static final RegistryObject<CreativeModeTab> ABYSS_SKY_TAB = CREATIVE_TABS.register("abyss_sky_tab", () ->
        CreativeModeTab.builder()
            .title(Component.translatable("creativetab.nd_abyss_sky.title"))
            .icon(() -> new ItemStack(AddonItems.MEGALODON_HEAD_FOSSIL.get()))
            .displayItems((parameters, output) -> {
                output.accept(AddonItems.MOSASAURUS_HEAD_FOSSIL.get());
                output.accept(AddonItems.MOSASAURUS_BODY_FOSSIL.get());
                output.accept(AddonItems.MOSASAURUS_TAIL_FOSSIL.get());

                output.accept(AddonItems.MEGALODON_HEAD_FOSSIL.get());
                output.accept(AddonItems.MEGALODON_BODY_FOSSIL.get());
                output.accept(AddonItems.MEGALODON_TAIL_FOSSIL.get());

                output.accept(AddonItems.QUETZALCOATLUS_HEAD_FOSSIL.get());
                output.accept(AddonItems.QUETZALCOATLUS_BODY_FOSSIL.get());
                output.accept(AddonItems.QUETZALCOATLUS_TAIL_FOSSIL.get());
            })
            .build()
    );
}
