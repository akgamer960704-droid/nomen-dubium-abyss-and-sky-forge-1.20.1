package dev.xylonity.nomendubium.client.entity.model.chimera.normal.body;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;

public abstract class ChimeraBodyModel extends NomenDubiumEntityModel<ChimeraEntity> {
    protected ChimeraBodyModel(ModelPart root, Gait gait, LegSpec... legSpecs) { super(root); }
    @Override public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
    public void moveToHead(PoseStack poseStack) {}
    public void moveToTail(PoseStack poseStack) {}
    public void moveToBack(PoseStack poseStack) {}
    public void moveToRider(PoseStack poseStack) {}

    protected static LegSpec leg(String upper, float phase) { return new LegSpec(upper, null, null, phase, 0.0F); }
    protected static LegSpec leg(String upper, float phase, float sitGroundOffset) { return new LegSpec(upper, null, null, phase, sitGroundOffset); }
    protected static LegSpec leg(String upper, String lower, String foot, float phase) { return new LegSpec(upper, lower, foot, phase, 0.0F); }
    protected static LegSpec leg(String upper, String lower, String foot, float phase, float sitGroundOffset) { return new LegSpec(upper, lower, foot, phase, sitGroundOffset); }

    protected enum Gait { HULKING, SHELLED, AVIAN, LANKY, PUFFY }
    protected record LegSpec(String upper, String lower, String foot, float phase, float sitGroundOffset) {}
}
