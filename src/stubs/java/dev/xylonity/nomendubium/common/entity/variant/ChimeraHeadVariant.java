package dev.xylonity.nomendubium.common.entity.variant;

public enum ChimeraHeadVariant implements ChimeraPartVariant {
    CRUNCHING, SHIELDED, SNARLED, BEAKED, SNORTING;
    public static ChimeraHeadVariant index(int index) { return values()[0]; }
    public int index() { return ordinal(); }
    @Override public ChimeraPartCategory category() { return ChimeraPartCategory.HEAD; }
}
