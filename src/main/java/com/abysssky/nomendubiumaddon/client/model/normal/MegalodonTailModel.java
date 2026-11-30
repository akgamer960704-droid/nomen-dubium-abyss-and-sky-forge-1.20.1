package com.abysssky.nomendubiumaddon.client.model.normal;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class MegalodonTailModel extends ChimeraTailModel {
    private final ModelPart tailPart, tipPart;

    public MegalodonTailModel(ModelPart root) {
        super(root, "tail_tip", 0.90F);
        this.tailPart = root.getChild("tail");
        this.tipPart = this.tailPart.getChild("tail_tip");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float swim = ((AddonChimera) entity).ndAbyssSky$getSwimAnimation(ageInTicks - entity.tickCount);
        float p = ageInTicks * (0.28F + 0.14F * swim) + limbSwing * 0.75F;
        float amp = 0.15F + 0.35F * swim;
        this.tailPart.yRot += Mth.sin(p) * amp;
        this.tipPart.yRot += Mth.sin(p - 0.85F) * amp * 1.35F;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-7.0F, -7.0F, 0.0F, 14.0F, 14.0F, 20.0F, new CubeDeformation(0.00F))
            .texOffs(69, 0).addBox(-1.0F, -11.0F, 10.0F, 2.0F, 5.0F, 6.0F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(86, 0).addBox(-3.0F, -4.0F, 0.0F, 6.0F, 8.0F, 10.0F, new CubeDeformation(0.00F))
            .texOffs(0, 35).addBox(-1.5F, -24.0F, 6.0F, 3.0F, 24.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(31, 35).addBox(-1.5F, 0.0F, 5.0F, 3.0F, 18.0F, 11.0F, new CubeDeformation(0.00F))
            .texOffs(60, 35).addBox(-1.0F, -28.0F, 12.0F, 2.0F, 9.0F, 8.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 19.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 128, 128);
    }
}
