package dev.xylonity.nomendubium.client.entity.model.chimera.normal.tail;

import dev.xylonity.nomendubium.client.entity.model.NomenDubiumEntityModel;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.client.model.geom.ModelPart;

public abstract class ChimeraTailModel extends NomenDubiumEntityModel<ChimeraEntity> {
    protected ChimeraTailModel(ModelPart root, String tipBone, float weight) { super(root); }
    @Override public void setupAnim(ChimeraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {}
}
