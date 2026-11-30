package dev.xylonity.nomendubium.client.entity.render.chimera;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import dev.xylonity.nomendubium.common.entity.variant.*;
import java.util.Map;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class ChimeraRenderer extends EntityRenderer<ChimeraEntity> {
    private Map<ChimeraBodyVariant, ?> bodies;
    private Map<ChimeraHeadVariant, ?> heads;
    private Map<ChimeraTailVariant, ?> tails;
    private Map<ChimeraBackVariant, ?> backs;

    public ChimeraRenderer(EntityRendererProvider.Context context) { super(context); }
    @Override public void render(ChimeraEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffers, int packedLight) { super.render(entity, entityYaw, partialTicks, poseStack, buffers, packedLight); }
    @Override public ResourceLocation getTextureLocation(ChimeraEntity entity) { return null; }
    private void renderRider(ChimeraEntity chimera, ChimeraBodyModel body, float partialTicks, PoseStack poseStack, MultiBufferSource buffers, int packedLight) {}
}
