package com.abysssky.nomendubiumaddon.client.model.skeleton;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public final class MosasaurusSkeletonBodyModel extends NomenDubiumEntityModel<SkeletonPartEntity> {
    public MosasaurusSkeletonBodyModel(ModelPart root) { super(root); }
    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-10.0F, -15.0F, -18.0F, 20.0F, 14.0F, 34.0F, new CubeDeformation(0.00F))
            .texOffs(109, 0).addBox(-2.0F, -17.0F, -22.0F, 4.0F, 4.0F, 44.0F, new CubeDeformation(0.00F))
            .texOffs(0, 49).addBox(0.0F, -21.0F, -20.0F, 0.0F, 5.0F, 40.0F, new CubeDeformation(0.00F))
            .texOffs(81, 49).addBox(-9.0F, -12.0F, 14.0F, 18.0F, 8.0F, 7.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -10.0F, 0.0F));
        PartDefinition L_front_flipper = body.addOrReplaceChild("L_front_flipper", CubeListBuilder.create()
            .texOffs(132, 49).addBox(-22.0F, -1.0F, -5.0F, 22.0F, 2.0F, 10.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-9.0F, -12.0F, -11.0F, 0.0F, 0.25F, -0.35F));
        PartDefinition R_front_flipper = body.addOrReplaceChild("R_front_flipper", CubeListBuilder.create()
            .texOffs(0, 95).mirror().addBox(0.0F, -1.0F, -5.0F, 22.0F, 2.0F, 10.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(9.0F, -12.0F, -11.0F, 0.0F, -0.25F, 0.35F));
        PartDefinition L_back_flipper = body.addOrReplaceChild("L_back_flipper", CubeListBuilder.create()
            .texOffs(65, 95).addBox(-18.0F, -1.0F, -4.0F, 18.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)), PartPose.offsetAndRotation(-9.0F, -12.0F, 13.0F, 0.0F, 0.35F, -0.35F));
        PartDefinition R_back_flipper = body.addOrReplaceChild("R_back_flipper", CubeListBuilder.create()
            .texOffs(118, 95).mirror().addBox(0.0F, -1.0F, -4.0F, 18.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offsetAndRotation(9.0F, -12.0F, 13.0F, 0.0F, -0.35F, 0.35F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -18.0F, -22.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -18.0F, 22.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -26.0F, 0.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
