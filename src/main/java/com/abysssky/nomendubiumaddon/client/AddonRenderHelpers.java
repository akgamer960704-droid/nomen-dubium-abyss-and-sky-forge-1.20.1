package com.abysssky.nomendubiumaddon.client;

import com.abysssky.nomendubiumaddon.NomenDubiumAbyssSky;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraBodyVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPaletteVariant;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;

public final class AddonRenderHelpers {

    private AddonRenderHelpers() {}

    public record RenderedBody(ChimeraBodyModel model, RenderedPart part) {}

    public record RenderedPart(
        NomenDubiumEntityModel<ChimeraEntity> model,
        ResourceLocation baseTexture,
        Map<ChimeraPaletteVariant, ResourceLocation> paletteSprites
    ) {}

    public record SkeletonEntry(
        NomenDubiumEntityModel<SkeletonPartEntity> model,
        ResourceLocation texture
    ) {}

    public static RenderedPart createAddonPart(NomenDubiumEntityModel<ChimeraEntity> model, String texture) {
        final Map<ChimeraPaletteVariant, ResourceLocation> sprites = new EnumMap<>(ChimeraPaletteVariant.class);
        for (final ChimeraPaletteVariant palette : ChimeraPaletteVariant.values()) {
            if (palette != ChimeraPaletteVariant.NORMAL) {
                sprites.put(palette, NomenDubiumAbyssSky.id("entity/chimera/" + texture + "_" + palette.parsedName()));
            }
        }
        return new RenderedPart(model, NomenDubiumAbyssSky.id("textures/entity/chimera/" + texture + ".png"), sprites);
    }

    public static RenderedBody createAddonBody(ChimeraBodyModel model, String texture) {
        return new RenderedBody(model, createAddonPart(model, texture));
    }

    public static void renderChimeraPart(
        RenderedPart part,
        ChimeraEntity entity,
        float limbSwing,
        float limbAmount,
        float age,
        float headYaw,
        float headPitch,
        PoseStack poses,
        MultiBufferSource buffers,
        int light
    ) {
        part.model().resetPose();
        part.model().setupAnim(entity, limbSwing, limbAmount, age, headYaw, headPitch);

        final VertexConsumer consumer;
        if (entity.getPaletteVariant() == ChimeraPaletteVariant.NORMAL) {
            consumer = buffers.getBuffer(part.model().renderType(part.baseTexture()));
        } else {
            final ResourceLocation spriteId = part.paletteSprites().get(entity.getPaletteVariant());
            if (spriteId != null) {
                final TextureAtlasSprite sprite = Minecraft.getInstance().getModelManager()
                    .getAtlas(Sheets.ARMOR_TRIMS_SHEET).getSprite(spriteId);
                consumer = sprite.wrap(buffers.getBuffer(part.model().renderType(Sheets.ARMOR_TRIMS_SHEET)));
            } else {
                consumer = buffers.getBuffer(part.model().renderType(part.baseTexture()));
            }
        }

        final int overlay = LivingEntityRenderer.getOverlayCoords(entity, 0.0F);
        part.model().renderToBuffer(poses, consumer, light, overlay, 1.0F, 1.0F, 1.0F, 1.0F);
    }

    public static void extractBaseBodies(Map<ChimeraBodyVariant, ?> source, Map<ChimeraBodyVariant, RenderedBody> target) {
        try {
            for (final Map.Entry<ChimeraBodyVariant, ?> entry : source.entrySet()) {
                final Object record = entry.getValue();
                final Method modelMethod = record.getClass().getDeclaredMethod("model");
                final Method partMethod = record.getClass().getDeclaredMethod("part");
                modelMethod.setAccessible(true);
                partMethod.setAccessible(true);
                final ChimeraBodyModel bodyModel = (ChimeraBodyModel) modelMethod.invoke(record);
                final RenderedPart part = extractSinglePart(partMethod.invoke(record));
                if (bodyModel != null && part != null) {
                    target.put(entry.getKey(), new RenderedBody(bodyModel, part));
                }
            }
        } catch (Exception e) {
            NomenDubiumAbyssSky.LOGGER.error("Failed to extract base Chimera bodies for addon rendering", e);
        }
    }

    public static <K extends Enum<K>> void extractBaseParts(Map<K, ?> source, Map<K, RenderedPart> target) {
        try {
            for (final Map.Entry<K, ?> entry : source.entrySet()) {
                final RenderedPart part = extractSinglePart(entry.getValue());
                if (part != null) {
                    target.put(entry.getKey(), part);
                }
            }
        } catch (Exception e) {
            NomenDubiumAbyssSky.LOGGER.error("Failed to extract base Chimera parts for addon rendering", e);
        }
    }

    @SuppressWarnings("unchecked")
    private static RenderedPart extractSinglePart(Object record) throws Exception {
        final Method modelMethod = record.getClass().getDeclaredMethod("model");
        final Method baseTexMethod = record.getClass().getDeclaredMethod("baseTexture");
        final Method spritesMethod = record.getClass().getDeclaredMethod("paletteSprites");
        modelMethod.setAccessible(true);
        baseTexMethod.setAccessible(true);
        spritesMethod.setAccessible(true);
        return new RenderedPart(
            (NomenDubiumEntityModel<ChimeraEntity>) modelMethod.invoke(record),
            (ResourceLocation) baseTexMethod.invoke(record),
            (Map<ChimeraPaletteVariant, ResourceLocation>) spritesMethod.invoke(record)
        );
    }
}
