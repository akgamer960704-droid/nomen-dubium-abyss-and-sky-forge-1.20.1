package com.abysssky.nomendubiumaddon.client.model.normal;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import dev.xylonity.nomendubium.client.entity.model.chimera.normal.body.ChimeraBodyModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public final class QuetzalcoatlusBodyModel extends ChimeraBodyModel {
    private final ModelPart lWing, lWingOuter, rWing, rWingOuter;

    public QuetzalcoatlusBodyModel(ModelPart root) {
        super(root, Gait.AVIAN,
            leg("L_leg", "L_calf", "L_foot", 0.0F, 0.9F),
            leg("R_leg", "R_calf", "R_foot", (float) Math.PI, 0.9F)
        );
        ModelPart body = root.getChild("body");
        this.lWing = body.getChild("L_wing");
        this.lWingOuter = this.lWing.getChild("L_wing_outer");
        this.rWing = body.getChild("R_wing");
        this.rWingOuter = this.rWing.getChild("R_wing_outer");
    }

    @Override
    public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        float partial = ageInTicks - entity.tickCount;
        float flight = Mth.clamp(((AddonChimera) entity).ndAbyssSky$getFlightAnimation(partial), 0.0F, 1.0F);
        float ground = 1.0F - flight;

        // Ground posture: folded azhdarchid wing-walking struts
        float walkSwing = Mth.cos(limbSwing * 0.72F) * 0.35F * Mth.clamp(limbSwingAmount, 0.0F, 1.0F);
        float foldedInnerZ = -1.25F;   // angled down to ground
        float foldedOuterZ = 2.45F;    // outer wing finger folded steeply up/back

        // Airborne posture: massive outstretched wings with deep soaring flaps
        float flapPhase = ageInTicks * 0.38F;
        float soarInnerZ = Mth.sin(flapPhase) * 0.42F;
        float soarOuterZ = Mth.sin(flapPhase - 0.65F) * 0.32F;

        this.lWing.zRot = Mth.lerp(flight, foldedInnerZ, soarInnerZ);
        this.lWing.xRot = walkSwing * ground;
        this.lWingOuter.zRot = Mth.lerp(flight, foldedOuterZ, soarOuterZ);

        this.rWing.zRot = -Mth.lerp(flight, foldedInnerZ, soarInnerZ);
        this.rWing.xRot = -walkSwing * ground;
        this.rWingOuter.zRot = -Mth.lerp(flight, foldedOuterZ, soarOuterZ);
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-8.0F, -16.0F, -15.0F, 16.0F, 16.0F, 30.0F, new CubeDeformation(0.00F))
            .texOffs(93, 0).addBox(-6.0F, 0.0F, -11.0F, 12.0F, 4.0F, 20.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, -28.0F, 0.0F));
        PartDefinition L_leg = body.addOrReplaceChild("L_leg", CubeListBuilder.create()
            .texOffs(158, 0).addBox(-3.0F, -2.0F, -3.0F, 6.0F, 18.0F, 6.0F, new CubeDeformation(0.00F)), PartPose.offset(-6.0F, -30.0F, 9.0F));
        PartDefinition L_calf = L_leg.addOrReplaceChild("L_calf", CubeListBuilder.create()
            .texOffs(183, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 15.0F, 1.0F));
        PartDefinition L_foot = L_calf.addOrReplaceChild("L_foot", CubeListBuilder.create()
            .texOffs(200, 0).addBox(-3.0F, 0.0F, -6.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)), PartPose.offset(0.0F, 13.0F, -1.0F));
        PartDefinition R_leg = body.addOrReplaceChild("R_leg", CubeListBuilder.create()
            .texOffs(229, 0).mirror().addBox(-3.0F, -2.0F, -3.0F, 6.0F, 18.0F, 6.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(6.0F, -30.0F, 9.0F));
        PartDefinition R_calf = R_leg.addOrReplaceChild("R_calf", CubeListBuilder.create()
            .texOffs(0, 47).mirror().addBox(-2.0F, -1.0F, -2.0F, 4.0F, 15.0F, 4.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 15.0F, 1.0F));
        PartDefinition R_foot = R_calf.addOrReplaceChild("R_foot", CubeListBuilder.create()
            .texOffs(17, 47).mirror().addBox(-3.0F, 0.0F, -6.0F, 6.0F, 2.0F, 8.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(0.0F, 13.0F, -1.0F));
        PartDefinition L_wing = body.addOrReplaceChild("L_wing", CubeListBuilder.create()
            .texOffs(46, 47).addBox(-28.0F, -2.5F, -3.0F, 28.0F, 5.0F, 6.0F, new CubeDeformation(0.00F))
            .texOffs(115, 47).addBox(-28.0F, 0.0F, 2.0F, 28.0F, 1.0F, 18.0F, new CubeDeformation(0.00F)), PartPose.offset(-8.0F, -38.0F, -9.0F));
        PartDefinition L_wing_outer = L_wing.addOrReplaceChild("L_wing_outer", CubeListBuilder.create()
            .texOffs(0, 67).addBox(-34.0F, -2.0F, -2.0F, 34.0F, 4.0F, 4.0F, new CubeDeformation(0.00F))
            .texOffs(77, 67).addBox(-34.0F, 0.0F, 1.0F, 34.0F, 1.0F, 16.0F, new CubeDeformation(0.00F)), PartPose.offset(-27.0F, 0.0F, 0.0F));
        PartDefinition R_wing = body.addOrReplaceChild("R_wing", CubeListBuilder.create()
            .texOffs(178, 67).mirror().addBox(0.0F, -2.5F, -3.0F, 28.0F, 5.0F, 6.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 85).mirror().addBox(0.0F, 0.0F, 2.0F, 28.0F, 1.0F, 18.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(8.0F, -38.0F, -9.0F));
        PartDefinition R_wing_outer = R_wing.addOrReplaceChild("R_wing_outer", CubeListBuilder.create()
            .texOffs(93, 85).mirror().addBox(0.0F, -2.0F, -2.0F, 34.0F, 4.0F, 4.0F, new CubeDeformation(0.00F)).mirror(false)
            .texOffs(0, 105).mirror().addBox(0.0F, 0.0F, 1.0F, 34.0F, 1.0F, 16.0F, new CubeDeformation(0.00F)).mirror(false), PartPose.offset(27.0F, 0.0F, 0.0F));
        PartDefinition head_connection = body.addOrReplaceChild("head_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -38.0F, -14.0F));
        PartDefinition tail_connection = body.addOrReplaceChild("tail_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -34.0F, 15.0F));
        PartDefinition extra_connection = body.addOrReplaceChild("extra_connection", CubeListBuilder.create(), PartPose.offset(0.0F, -44.0F, -2.0F));
        return LayerDefinition.create(mesh, 256, 256);
    }
}
