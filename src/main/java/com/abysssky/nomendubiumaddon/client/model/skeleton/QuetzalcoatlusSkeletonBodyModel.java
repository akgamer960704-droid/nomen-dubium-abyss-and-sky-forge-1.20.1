package com.abysssky.nomendubiumaddon.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class QuetzalcoatlusSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public QuetzalcoatlusSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-7.0F, -14.0F, -14.0F, 14.0F, 12.0F, 26.0F, new CubeDeformation(0.00F))
            .texOffs(81, 0).addBox(-1.5F, -15.0F, -15.0F, 3.0F, 3.0F, 30.0F, new CubeDeformation(0.00F))
            .texOffs(148, 0).addBox(-4.0F, -2.0F, -10.0F, 8.0F, 4.0F, 14.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -28.0F, 0.0F));
        PartDefinition L_leg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(193, 0).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 30.0F, 3.0F, new CubeDeformation(0.00F))
            .texOffs(206, 0).addBox(-3.0F, 28.0F, -5.0F, 6.0F, 2.0F, 7.0F, new CubeDeformation(0.00F)), PartPose.offset(-6.0F, -30.0F, 9.0F));
        PartDefinition R_leg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(233, 0).mirror().addBox(-1.5F, -1.0F, -1.5F, 3.0F, 30.0F, 3.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 39).mirror().addBox(-3.0F, 28.0F, -5.0F, 6.0F, 2.0F, 7.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.0F, -30.0F, 9.0F));
        PartDefinition L_wing = body.addOrReplaceChild("L_wing", CubeListBuilder.create()
            .texOffs(27, 39).addBox(-28.0F, -1.5F, -2.0F, 28.0F, 3.0F, 4.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-8.0F, -38.0F, -9.0F, 0.0F, 0.0F, -0.35F));
        PartDefinition L_wing_outer = L_wing.addOrReplaceChild("L_wing_outer", CubeListBuilder.create()
            .texOffs(92, 39).addBox(-34.0F, -1.0F, -1.5F, 34.0F, 2.0F, 3.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-27.0F, 0.0F, 0.0F, 0.0F, 0.18F, 0.55F));
        PartDefinition R_wing = body.addOrReplaceChild("R_wing", CubeListBuilder.create()
            .texOffs(167, 39).mirror().addBox(0.0F, -1.5F, -2.0F, 28.0F, 3.0F, 4.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(8.0F, -38.0F, -9.0F, 0.0F, 0.0F, 0.35F));
        PartDefinition R_wing_outer = R_wing.addOrReplaceChild("R_wing_outer", CubeListBuilder.create()
            .texOffs(0, 49).mirror().addBox(0.0F, -1.0F, -1.5F, 34.0F, 2.0F, 3.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(27.0F, 0.0F, 0.0F, 0.0F, -0.18F, -0.55F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -38.0F, -14.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -34.0F, 15.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -44.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
