package com.abysssky.nomendubiumaddon.mixin;

import com.abysssky.nomendubiumaddon.client.AddonModelLayers;
import com.abysssky.nomendubiumaddon.client.AddonRenderHelpers;
import com.abysssky.nomendubiumaddon.client.AddonRenderHelpers.RenderedBody;
import com.abysssky.nomendubiumaddon.client.AddonRenderHelpers.RenderedPart;
import com.abysssky.nomendubiumaddon.client.model.normal.MegalodonBodyModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MegalodonHeadModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MegalodonTailModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MosasaurusBodyModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MosasaurusHeadModel;
import com.abysssky.nomendubiumaddon.client.model.normal.MosasaurusTailModel;
import com.abysssky.nomendubiumaddon.client.model.normal.QuetzalcoatlusBodyModel;
import com.abysssky.nomendubiumaddon.client.model.normal.QuetzalcoatlusHeadModel;
import com.abysssky.nomendubiumaddon.client.model.normal.QuetzalcoatlusTailModel;
import com.abysssky.nomendubiumaddon.common.AddonChimera;
import com.abysssky.nomendubiumaddon.common.AddonPartType;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.client.entity.render.chimera.ChimeraRenderer;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraBackVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraBodyVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraHeadVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraTailVariant;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChimeraRenderer.class)
public abstract class ChimeraRendererMixin extends EntityRenderer<ChimeraEntity> {

    @Shadow(remap = false) @Final private Map<ChimeraBodyVariant, ?> bodies;
    @Shadow(remap = false) @Final private Map<ChimeraHeadVariant, ?> heads;
    @Shadow(remap = false) @Final private Map<ChimeraTailVariant, ?> tails;
    @Shadow(remap = false) @Final private Map<ChimeraBackVariant, ?> backs;

    @Shadow(remap = false)
    private void renderRider(ChimeraEntity chimera, ChimeraBodyModel body, float partialTicks, PoseStack poseStack, MultiBufferSource buffers, int packedLight) {
        throw new AssertionError();
    }

    @Unique private final Map<AddonPartType, RenderedBody> ndAbyssSky$addonBodies = new EnumMap<>(AddonPartType.class);
    @Unique private final Map<AddonPartType, RenderedPart> ndAbyssSky$addonHeads = new EnumMap<>(AddonPartType.class);
    @Unique private final Map<AddonPartType, RenderedPart> ndAbyssSky$addonTails = new EnumMap<>(AddonPartType.class);

    @Unique private final Map<ChimeraBodyVariant, RenderedBody> ndAbyssSky$baseBodies = new EnumMap<>(ChimeraBodyVariant.class);
    @Unique private final Map<ChimeraHeadVariant, RenderedPart> ndAbyssSky$baseHeads = new EnumMap<>(ChimeraHeadVariant.class);
    @Unique private final Map<ChimeraTailVariant, RenderedPart> ndAbyssSky$baseTails = new EnumMap<>(ChimeraTailVariant.class);
    @Unique private final Map<ChimeraBackVariant, RenderedPart> ndAbyssSky$baseBacks = new EnumMap<>(ChimeraBackVariant.class);

    protected ChimeraRendererMixin(EntityRendererProvider.Context context) {
        super(context);
    }

    @Inject(method = "<init>", at = @At("TAIL"), remap = false)
    private void ndAbyssSky$initModels(EntityRendererProvider.Context context, CallbackInfo ci) {
        this.ndAbyssSky$addonBodies.put(
            AddonPartType.MOSASAURUS_BODY,
            AddonRenderHelpers.createAddonBody(new MosasaurusBodyModel(context.bakeLayer(AddonModelLayers.MOSASAURUS_BODY)), AddonPartType.MOSASAURUS_BODY.livingTexture())
        );
        this.ndAbyssSky$addonBodies.put(
            AddonPartType.MEGALODON_BODY,
            AddonRenderHelpers.createAddonBody(new MegalodonBodyModel(context.bakeLayer(AddonModelLayers.MEGALODON_BODY)), AddonPartType.MEGALODON_BODY.livingTexture())
        );
        this.ndAbyssSky$addonBodies.put(
            AddonPartType.QUETZALCOATLUS_BODY,
            AddonRenderHelpers.createAddonBody(new QuetzalcoatlusBodyModel(context.bakeLayer(AddonModelLayers.QUETZALCOATLUS_BODY)), AddonPartType.QUETZALCOATLUS_BODY.livingTexture())
        );

        this.ndAbyssSky$addonHeads.put(
            AddonPartType.MOSASAURUS_HEAD,
            AddonRenderHelpers.createAddonPart(new MosasaurusHeadModel(context.bakeLayer(AddonModelLayers.MOSASAURUS_HEAD)), AddonPartType.MOSASAURUS_HEAD.livingTexture())
        );
        this.ndAbyssSky$addonHeads.put(
            AddonPartType.MEGALODON_HEAD,
            AddonRenderHelpers.createAddonPart(new MegalodonHeadModel(context.bakeLayer(AddonModelLayers.MEGALODON_HEAD)), AddonPartType.MEGALODON_HEAD.livingTexture())
        );
        this.ndAbyssSky$addonHeads.put(
            AddonPartType.QUETZALCOATLUS_HEAD,
            AddonRenderHelpers.createAddonPart(new QuetzalcoatlusHeadModel(context.bakeLayer(AddonModelLayers.QUETZALCOATLUS_HEAD)), AddonPartType.QUETZALCOATLUS_HEAD.livingTexture())
        );

        this.ndAbyssSky$addonTails.put(
            AddonPartType.MOSASAURUS_TAIL,
            AddonRenderHelpers.createAddonPart(new MosasaurusTailModel(context.bakeLayer(AddonModelLayers.MOSASAURUS_TAIL)), AddonPartType.MOSASAURUS_TAIL.livingTexture())
        );
        this.ndAbyssSky$addonTails.put(
            AddonPartType.MEGALODON_TAIL,
            AddonRenderHelpers.createAddonPart(new MegalodonTailModel(context.bakeLayer(AddonModelLayers.MEGALODON_TAIL)), AddonPartType.MEGALODON_TAIL.livingTexture())
        );
        this.ndAbyssSky$addonTails.put(
            AddonPartType.QUETZALCOATLUS_TAIL,
            AddonRenderHelpers.createAddonPart(new QuetzalcoatlusTailModel(context.bakeLayer(AddonModelLayers.QUETZALCOATLUS_TAIL)), AddonPartType.QUETZALCOATLUS_TAIL.livingTexture())
        );

        AddonRenderHelpers.extractBaseBodies(this.bodies, this.ndAbyssSky$baseBodies);
        AddonRenderHelpers.extractBaseParts(this.heads, this.ndAbyssSky$baseHeads);
        AddonRenderHelpers.extractBaseParts(this.tails, this.ndAbyssSky$baseTails);
        AddonRenderHelpers.extractBaseParts(this.backs, this.ndAbyssSky$baseBacks);
    }

    @Inject(
        method = "render(Lnet/minecraft/world/entity/Entity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ndAbyssSky$render(Entity rawEntity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffers, int packedLight, CallbackInfo ci) {
        if (!(rawEntity instanceof ChimeraEntity entity)) {
            return;
        }
        final AddonChimera addon = (AddonChimera) entity;
        if (!addon.ndAbyssSky$hasAnyAddonPart()) {
            return;
        }

        final AddonPartType addonBodyType = addon.ndAbyssSky$getAddonBody();
        final RenderedBody body = addonBodyType != null
            ? this.ndAbyssSky$addonBodies.get(addonBodyType)
            : this.ndAbyssSky$baseBodies.get(entity.getBodyVariant());

        if (body == null) {
            return;
        }

        final AddonPartType addonHeadType = addon.ndAbyssSky$getAddonHead();
        final RenderedPart head = addonHeadType != null
            ? this.ndAbyssSky$addonHeads.get(addonHeadType)
            : this.ndAbyssSky$baseHeads.get(entity.getHeadVariant());

        final AddonPartType addonTailType = addon.ndAbyssSky$getAddonTail();
        final RenderedPart tail = addonTailType != null
            ? this.ndAbyssSky$addonTails.get(addonTailType)
            : this.ndAbyssSky$baseTails.get(entity.getTailVariant());

        final RenderedPart back = this.ndAbyssSky$baseBacks.get(entity.getBackVariant());

        final float age = entity.tickCount + partialTicks;
        final float limbSwing = entity.walkAnimation.position(partialTicks);
        final float limbAmount = entity.walkAnimation.speed(partialTicks);
        final float bodyYaw = Mth.rotLerp(partialTicks, entity.yBodyRotO, entity.yBodyRot);
        final float headYaw = Mth.wrapDegrees(Mth.rotLerp(partialTicks, entity.yHeadRotO, entity.yHeadRot) - bodyYaw);
        final float headPitch = Mth.lerp(partialTicks, entity.xRotO, entity.getXRot());

        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - bodyYaw));
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.501F, 0.0F);

        AddonRenderHelpers.renderChimeraPart(body.part(), entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);

        if (head != null) {
            poseStack.pushPose();
            body.model().moveToHead(poseStack);
            AddonRenderHelpers.renderChimeraPart(head, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            poseStack.popPose();
        }

        if (tail != null) {
            poseStack.pushPose();
            body.model().moveToTail(poseStack);
            AddonRenderHelpers.renderChimeraPart(tail, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            poseStack.popPose();
        }

        if (back != null) {
            poseStack.pushPose();
            body.model().moveToBack(poseStack);
            AddonRenderHelpers.renderChimeraPart(back, entity, limbSwing, limbAmount, age, headYaw, headPitch, poseStack, buffers, packedLight);
            poseStack.popPose();
        }

        this.renderRider(entity, body.model(), partialTicks, poseStack, buffers, packedLight);
        poseStack.popPose();

        super.render(entity, entityYaw, partialTicks, poseStack, buffers, packedLight);
        ci.cancel();
    }

    @Inject(
        method = "getTextureLocation(Lnet/minecraft/world/entity/Entity;)Lnet/minecraft/resources/ResourceLocation;",
        at = @At("HEAD"),
        cancellable = true
    )
    private void ndAbyssSky$getTextureLocation(Entity rawEntity, CallbackInfoReturnable<ResourceLocation> cir) {
        if (!(rawEntity instanceof ChimeraEntity entity)) {
            return;
        }
        final AddonPartType addonBodyType = ((AddonChimera) entity).ndAbyssSky$getAddonBody();
        if (addonBodyType != null) {
            final RenderedBody body = this.ndAbyssSky$addonBodies.get(addonBodyType);
            if (body != null) {
                cir.setReturnValue(body.part().baseTexture());
            }
        }
    }
}
