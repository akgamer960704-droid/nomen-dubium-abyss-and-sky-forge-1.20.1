package com.abysssky.nomendubiumaddon.client.model.normal;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class MosasaurusTailModel extends ChimeraTailModel {
    private final ModelPart tailPart, tipPart;

    public MosasaurusTailModel(ModelPart root) {
        super(root, "tail_tip", 0.85F);
        this.tailPart = root.getChild("tail");
        this.tipPart = this.tailPart.getChild("tail_tip");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swim = ((AddonChimera) entity).ndAbyssSky$getSwimAnimation(ageInTicks - entity.tickCount);
        if (swim > 0.01F) {
            float p = ageInTicks * 0.34F + limbSwing * 0.8F;
            this.tailPart.yRot += Mth.sin(p) * 0.32F * swim;
            this.tipPart.yRot += Mth.sin(p - 0.9F) * 0.45F * swim;
        }
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6.0F, -6.0F, 0.0F, 12.0F, 12.0F, 22.0F, new CubeDeformation(0.00F))
            .texOffs(69, 0).addBox(0.0F, -10.0F, 2.0F, 0.0F, 5.0F, 20.0F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(0, 35).addBox(-3.5F, -4.0F, 0.0F, 7.0F, 8.0F, 24.0F, new CubeDeformation(0.00F))
            .texOffs(63, 35).addBox(-1.0F, -13.0F, 14.0F, 2.0F, 14.0F, 16.0F, new CubeDeformation(0.00F))
            .texOffs(0, 68).addBox(-1.0F, 2.0F, 16.0F, 2.0F, 10.0F, 14.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 21.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
