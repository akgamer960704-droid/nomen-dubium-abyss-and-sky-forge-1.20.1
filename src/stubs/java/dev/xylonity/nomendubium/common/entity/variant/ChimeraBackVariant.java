package dev.xylonity.nomendubium.common.entity.variant;

public enum ChimeraBackVariant implements ChimeraPartVariant {
    NONE, BONEY_PLATES, DORSAL_SCALES, SPIKES, SPINE_SAIL, THORNS;
    public static ChimeraBackVariant index(int index) { return values()[0]; }
    public static ChimeraBackVariant[] fossilValues() { return values(); }
    public int index() { return ordinal(); }
    @Override public ChimeraPartCategory category() { return ChimeraPartCategory.BACK; }
}
