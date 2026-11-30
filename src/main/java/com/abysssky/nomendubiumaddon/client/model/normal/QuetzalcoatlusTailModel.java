package com.abysssky.nomendubiumaddon.client.model.normal;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.ChimeraModelConnections;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail.ChimeraTailModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class QuetzalcoatlusTailModel extends ChimeraTailModel {
    private final ModelPart tailPart;

    public QuetzalcoatlusTailModel(ModelPart root) {
        super(root, "tail_tip", 0.75F);
        this.tailPart = root.getChild("tail");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float flight = ((AddonChimera) entity).ndAbyssSky$getFlightAnimation(ageInTicks - entity.tickCount);
        this.tailPart.xRot += 0.25F * flight;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-3.0F, -3.0F, 0.0F, 6.0F, 6.0F, 10.0F, new CubeDeformation(0.00F)), ChimeraModelConnections.alignToConnection(0.0F, 0.0F, 0.0F));
        PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(33, 0).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 12.0F, new CubeDeformation(0.00F))
            .texOffs(0, 17).addBox(-5.0F, 0.0F, 4.0F, 10.0F, 1.0F, 9.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 0.0F, 9.0F));
        PartDefinition body_connection = tail.addOrReplaceChild("body_connection", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, 64, 64);
    }
}
