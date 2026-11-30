package dev.xylonity.nomendubium.common.entity.skeleton;

import dev.xylonity.nomendubium.common.entity.variant.*;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public enum SkeletonPartType {
    HULKING_BODY, SHELLED_BODY, AVIAN_BODY, LANKY_BODY, PUFFY_BODY,
    CRUNCHING_HEAD, SHIELDED_HEAD, SNARLED_HEAD, BEAKED_HEAD, SNORTING_HEAD,
    SPIKED_TAIL, STUBBY_TAIL, CLUBBED_TAIL, FAN_TAIL, SPEARED_TAIL,
    BONEY_PLATES_BACK, DORSAL_SCALES_BACK, SPIKES_BACK, SPINE_SAIL_BACK, THORNS_BACK;

    public static SkeletonPartType index(int index) { return HULKING_BODY; }
    public static SkeletonPartType byFossilPart(String fossilPart) { return null; }
    public String fossilPart() { return ""; }
    public ChimeraPartVariant variant() { return ChimeraBodyVariant.HULKING; }
    public ChimeraPartCategory category() { return ChimeraPartCategory.BODY; }
    public String texture() { return ""; }
    public int index() { return ordinal(); }
    public boolean isBody() { return true; }
    public Vec3 attachmentOffset(ChimeraPartCategory attachment, float yaw) { return Vec3.ZERO; }
    public AABB interactionBox(Vec3 position, float yaw) { return new AABB(0, 0, 0, 1, 1, 1); }
    public EntityDimensions entityDimensions() { return EntityDimensions.fixed(1, 1); }
}
