package dev.xylonity.nomendubium.client.projectile.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class SkeletonPartRenderer extends EntityRenderer<SkeletonPartEntity> {
    public SkeletonPartRenderer(EntityRendererProvider.Context context) { super(context); }
    @Override public void render(SkeletonPartEntity entity, float entityYaw, float partialTicks, PoseStack poses, MultiBufferSource buffers, int packedLight) { super.render(entity, entityYaw, partialTicks, poses, buffers, packedLight); }
    @Override public ResourceLocation getTextureLocation(SkeletonPartEntity entity) { return null; }
    private static void applyRevivalAnimation(SkeletonPartEntity entity, float partialTicks, PoseStack poses) {}
}
