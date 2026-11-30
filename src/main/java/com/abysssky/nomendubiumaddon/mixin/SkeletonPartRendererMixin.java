package com.abysssky.nomendubiumaddon.mixin;

import com.abysssky.nomendubiumaddon.NomenDubiumAbyssSky;
import com.abysssky.nomendubiumaddon.client.AddonModelLayers;
import com.abysssky.nomendubiumaddon.client.AddonRenderHelpers.SkeletonEntry;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MegalodonSkeletonBodyModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MegalodonSkullModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MegalodonTailFossilModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MosasaurusSkeletonBodyModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MosasaurusSkullModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.MosasaurusTailFossilModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.QuetzalcoatlusSkeletonBodyModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.QuetzalcoatlusSkullModel;
import com.abysssky.nomendubiumaddon.client.model.skeleton.QuetzalcoatlusTailFossilModel;
import com.abysssky.nomendubiumaddon.common.AddonPartType;
import com.abysssky.nomendubiumaddon.common.AddonSkeletonPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.client.projectile.renderer.SkeletonPartRenderer;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SkeletonPartRenderer.class)
public abstract class SkeletonPartRendererMixin extends EntityRenderer<SkeletonPartEntity> {

    @Shadow(remap = false)
    private static void applyRevivalAnimation(SkeletonPartEntity entity, float partialTicks, PoseStack poses) {
        throw new AssertionError();
    }

    @Unique
    private final Map<AddonPartType, SkeletonEntry> ndAbyssSky$skeletonParts = new EnumMap<>(AddonPartType.class);

    protected SkeletonPartRendererMixin(EntityRendererProvider.Context context) {
        super(context);
    }

    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    private void ndAbyssSky$initSkeletonModels(EntityRendererProvider.Context context, CallbackInfo ci) {
        ndAbyssSky$put(AddonPartType.MOSASAURUS_BODY, new MosasaurusSkeletonBodyModel(context.bakeLayer(AddonModelLayers.MOSASAURUS_SKELETON_BODY)));
        ndAbyssSky$put(AddonPartType.MOSASAURUS_HEAD, new MosasaurusSkullModel(context.bakeLayer(AddonModelLayers.MOSASAURUS_SKELETON_HEAD)));
        ndAbyssSky$put(AddonPartType.MOSASAURUS_TAIL, new MosasaurusTailFossilModel(context.bakeLayer(AddonModelLayers.MOSASAURUS_SKELETON_TAIL)));

        ndAbyssSky$put(AddonPartType.MEGALODON_BODY, new MegalodonSkeletonBodyModel(context.bakeLayer(AddonModelLayers.MEGALODON_SKELETON_BODY)));
        ndAbyssSky$put(AddonPartType.MEGALODON_HEAD, new MegalodonSkullModel(context.bakeLayer(AddonModelLayers.MEGALODON_SKELETON_HEAD)));
        ndAbyssSky$put(AddonPartType.MEGALODON_TAIL, new MegalodonTailFossilModel(context.bakeLayer(AddonModelLayers.MEGALODON_SKELETON_TAIL)));

        ndAbyssSky$put(AddonPartType.QUETZALCOATLUS_BODY, new QuetzalcoatlusSkeletonBodyModel(context.bakeLayer(AddonModelLayers.QUETZALCOATLUS_SKELETON_BODY)));
        ndAbyssSky$put(AddonPartType.QUETZALCOATLUS_HEAD, new QuetzalcoatlusSkullModel(context.bakeLayer(AddonModelLayers.QUETZALCOATLUS_SKELETON_HEAD)));
        ndAbyssSky$put(AddonPartType.QUETZALCOATLUS_TAIL, new QuetzalcoatlusTailFossilModel(context.bakeLayer(AddonModelLayers.QUETZALCOATLUS_SKELETON_TAIL)));
    }

    @Inject(
        method = "render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ndAbyssSky$renderSkeleton(Entity rawEntity, float entityYaw, float partialTicks, PoseStack poses, MultiBufferSource buffers, int packedLight, CallbackInfo ci) {
        if (!(rawEntity instanceof SkeletonPartEntity entity)) {
            return;
        }
        final AddonPartType addonPart = ((AddonSkeletonPart) entity).ndAbyssSky$getAddonPart();
        if (addonPart == null) {
            return;
        }

        final SkeletonEntry entry = this.ndAbyssSky$skeletonParts.get(addonPart);
        if (entry == null) {
            return;
        }

        poses.pushPose();
        applyRevivalAnimation(entity, partialTicks, poses);

        poses.mulPose(Axis.YP.rotationDegrees(180.0F - Mth.lerp(partialTicks, entity.yRotO, entity.getYRot())));
        poses.scale(-1.0F, -1.0F, 1.0F);
        if (addonPart.isBody()) {
            poses.translate(0.0F, -1.501F, 0.0F);
        }

        entry.model().resetPose();
        entry.model().setupAnim(entity, 0.0F, 0.0F, entity.tickCount + partialTicks, 0.0F, 0.0F);

        final VertexConsumer consumer = buffers.getBuffer(entry.model().renderType(entry.texture()));
        entry.model().renderToBuffer(poses, consumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poses.popPose();

        super.render(entity, entityYaw, partialTicks, poses, buffers, packedLight);
        ci.cancel();
    }

    @Inject(
        method = "getTextureLocation(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/resources/ResourceLocation;",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ndAbyssSky$getTextureLocation(Entity rawEntity, CallbackInfoReturnable<ResourceLocation> cir) {
        if (!(rawEntity instanceof SkeletonPartEntity entity)) {
            return;
        }
        final AddonPartType addonPart = ((AddonSkeletonPart) entity).ndAbyssSky$getAddonPart();
        if (addonPart != null) {
            final SkeletonEntry entry = this.ndAbyssSky$skeletonParts.get(addonPart);
            if (entry != null) {
                cir.setReturnValue(entry.texture());
            }
        }
    }

    @Unique
    private void ndAbyssSky$put(AddonPartType type, NomenDubiumEntityModel<SkeletonPartEntity> model) {
        this.ndAbyssSky$skeletonParts.put(type, new SkeletonEntry(model, NomenDubiumAbyssSky.id("textures/entity/skeleton/" + type.skeletonTexture() + ".png")));
    }
}
