package com.abysssky.nomendubiumaddon.client;

import com.abysssky.nomendubiumaddon.NomenDubiumAbyssSky;
import com.abysssky.nomendubiumaddon.client.model.normal.MegalodonBodyModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MegalodonHeadModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MegalodonTailModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MosasaurusBodyModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MosasaurusHeadModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MosasaurusTailModel;
import com.abysssky.nomendubiumaddon.client.model.normal.QuetzalcoatlusBodyModel;
import com.abysssky.nomendubiumaddon.client.model.normal.QuetzalcoatlusHeadModel;
import com.abysssky.nomendubiumaddon.client.model.normal.QuetzalcoatlusTailModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MegalodonSkeletonBodyModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MegalodonSkullModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MegalodonTailFossilModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MosasaurusSkeletonBodyModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MosasaurusSkullModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MosasaurusTailFossilModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.QuetzalcoatlusSkeletonBodyModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.QuetzalcoatlusSkullModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.QuetzalcoatlusTailFossilModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = NomenDubiumAbyssSky.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class AddonModelLayers {

    public static final ModelLayerLocation MOSASAURUS_BODY = layer("chimera/mosasaurus_body");
    public static final ModelLayerLocation MOSASAURUS_HEAD = layer("chimera/mosasaurus_head");
    public static final ModelLayerLocation MOSASAURUS_TAIL = layer("chimera/mosasaurus_tail");

    public static final ModelLayerLocation MEGALODON_BODY = layer("chimera/megalodon_body");
    public static final ModelLayerLocation MEGALODON_HEAD = layer("chimera/megalodon_head");
    public static final ModelLayerLocation MEGALODON_TAIL = layer("chimera/megalodon_tail");

    public static final ModelLayerLocation QUETZALCOATLUS_BODY = layer("chimera/quetzalcoatlus_body");
    public static final ModelLayerLocation QUETZALCOATLUS_HEAD = layer("chimera/quetzalcoatlus_head");
    public static final ModelLayerLocation QUETZALCOATLUS_TAIL = layer("chimera/quetzalcoatlus_tail");

    public static final ModelLayerLocation MOSASAURUS_SKELETON_BODY = layer("skeleton/mosasaurus_body");
    public static final ModelLayerLocation MOSASAURUS_SKELETON_HEAD = layer("skeleton/mosasaurus_head");
    public static final ModelLayerLocation MOSASAURUS_SKELETON_TAIL = layer("skeleton/mosasaurus_tail");

    public static final ModelLayerLocation MEGALODON_SKELETON_BODY = layer("skeleton/megalodon_body");
    public static final ModelLayerLocation MEGALODON_SKELETON_HEAD = layer("skeleton/megalodon_head");
    public static final ModelLayerLocation MEGALODON_SKELETON_TAIL = layer("skeleton/megalodon_tail");

    public static final ModelLayerLocation QUETZALCOATLUS_SKELETON_BODY = layer("skeleton/quetzalcoatlus_body");
    public static final ModelLayerLocation QUETZALCOATLUS_SKELETON_HEAD = layer("skeleton/quetzalcoatlus_head");
    public static final ModelLayerLocation QUETZALCOATLUS_SKELETON_TAIL = layer("skeleton/quetzalcoatlus_tail");

    private static ModelLayerLocation layer(String name) {
        return new ModelLayerLocation(NomenDubiumAbyssSky.id(name), "main");
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(MOSASAURUS_BODY, MosasaurusBodyModel::createLayer);
        event.registerLayerDefinition(MOSASAURUS_HEAD, MosasaurusHeadModel::createLayer);
        event.registerLayerDefinition(MOSASAURUS_TAIL, MosasaurusTailModel::createLayer);

        event.registerLayerDefinition(MEGALODON_BODY, MegalodonBodyModel::createLayer);
        event.registerLayerDefinition(MEGALODON_HEAD, MegalodonHeadModel::createLayer);
        event.registerLayerDefinition(MEGALODON_TAIL, MegalodonTailModel::createLayer);

        event.registerLayerDefinition(QUETZALCOATLUS_BODY, QuetzalcoatlusBodyModel::createLayer);
        event.registerLayerDefinition(QUETZALCOATLUS_HEAD, QuetzalcoatlusHeadModel::createLayer);
        event.registerLayerDefinition(QUETZALCOATLUS_TAIL, QuetzalcoatlusTailModel::createLayer);

        event.registerLayerDefinition(MOSASAURUS_SKELETON_BODY, MosasaurusSkeletonBodyModel::createLayer);
        event.registerLayerDefinition(MOSASAURUS_SKELETON_HEAD, MosasaurusSkullModel::createLayer);
        event.registerLayerDefinition(MOSASAURUS_SKELETON_TAIL, MosasaurusTailFossilModel::createLayer);

        event.registerLayerDefinition(MEGALODON_SKELETON_BODY, MegalodonSkeletonBodyModel::createLayer);
        event.registerLayerDefinition(MEGALODON_SKELETON_HEAD, MegalodonSkullModel::createLayer);
        event.registerLayerDefinition(MEGALODON_SKELETON_TAIL, MegalodonTailFossilModel::createLayer);

        event.registerLayerDefinition(QUETZALCOATLUS_SKELETON_BODY, QuetzalcoatlusSkeletonBodyModel::createLayer);
        event.registerLayerDefinition(QUETZALCOATLUS_SKELETON_HEAD, QuetzalcoatlusSkullModel::createLayer);
        event.registerLayerDefinition(QUETZALCOATLUS_SKELETON_TAIL, QuetzalcoatlusTailFossilModel::createLayer);
    }
}
