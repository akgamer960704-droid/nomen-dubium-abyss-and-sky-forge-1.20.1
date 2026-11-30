package dev.xylonity.nomendubium.client.entity.model.chimera.normal.head;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;

public abstract class ChimeraHeadModel extends NomenDubiumEntityModel<ChimeraEntity> {
    protected final ModelPart head;
    protected final ModelPart jaw;
    protected ChimeraHeadModel(ModelPart root, String headBone, float lookWeight, String... jawPath) {
        super(root);
        this.head = null;
        this.jaw = null;
    }
    @Override public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
    public static float smoothstep(float value) { return value; }
}
