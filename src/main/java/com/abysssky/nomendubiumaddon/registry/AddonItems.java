package com.abysssky.nomendubiumaddon.registry;

import com.abysssky.nomendubiumaddon.NomenDubiumAbyssSky;
import com.abysssky.nomendubiumaddon.common.AddonPartType;
import com.abysssky.nomendubiumaddon.common.item.AddonFossilItem;
import dev.xylonity.nomendubium.common.item.fossil.util.FossilCategory;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.Nullable;

public final class AddonItems {

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, NomenDubiumAbyssSky.MOD_ID);

    public static final RegistryObject<Item> MOSASAURUS_BODY_FOSSIL = registerFossil("mosasaurus_body_fossil", AddonPartType.MOSASAURUS_BODY);
    public static final RegistryObject<Item> MOSASAURUS_HEAD_FOSSIL = registerFossil("mosasaurus_head_fossil", AddonPartType.MOSASAURUS_HEAD);
    public static final RegistryObject<Item> MOSASAURUS_TAIL_FOSSIL = registerFossil("mosasaurus_tail_fossil", AddonPartType.MOSASAURUS_TAIL);

    public static final RegistryObject<Item> MEGALODON_BODY_FOSSIL = registerFossil("megalodon_body_fossil", AddonPartType.MEGALODON_BODY);
    public static final RegistryObject<Item> MEGALODON_HEAD_FOSSIL = registerFossil("megalodon_head_fossil", AddonPartType.MEGALODON_HEAD);
    public static final RegistryObject<Item> MEGALODON_TAIL_FOSSIL = registerFossil("megalodon_tail_fossil", AddonPartType.MEGALODON_TAIL);

    public static final RegistryObject<Item> QUETZALCOATLUS_BODY_FOSSIL = registerFossil("quetzalcoatlus_body_fossil", AddonPartType.QUETZALCOATLUS_BODY);
    public static final RegistryObject<Item> QUETZALCOATLUS_HEAD_FOSSIL = registerFossil("quetzalcoatlus_head_fossil", AddonPartType.QUETZALCOATLUS_HEAD);
    public static final RegistryObject<Item> QUETZALCOATLUS_TAIL_FOSSIL = registerFossil("quetzalcoatlus_tail_fossil", AddonPartType.QUETZALCOATLUS_TAIL);

    private static RegistryObject<Item> registerFossil(String name, AddonPartType partType) {
        return ITEMS.register(name, () -> new AddonFossilItem(partType, new Item.Properties().stacksTo(1)));
    }

    @Nullable
    public static Item randomFossilForCategory(FossilCategory category, RandomSource random) {
        return switch (category) {
            case BODY -> switch (random.nextInt(3)) {
                case 0 -> MOSASAURUS_BODY_FOSSIL.get();
                case 1 -> MEGALODON_BODY_FOSSIL.get();
                default -> QUETZALCOATLUS_BODY_FOSSIL.get();
            };
            case HEAD -> switch (random.nextInt(3)) {
                case 0 -> MOSASAURUS_HEAD_FOSSIL.get();
                case 1 -> MEGALODON_HEAD_FOSSIL.get();
                default -> QUETZALCOATLUS_HEAD_FOSSIL.get();
            };
            case TAIL -> switch (random.nextInt(3)) {
                case 0 -> MOSASAURUS_TAIL_FOSSIL.get();
                case 1 -> MEGALODON_TAIL_FOSSIL.get();
                default -> QUETZALCOATLUS_TAIL_FOSSIL.get();
            };
            default -> null;
        };
    }
}
