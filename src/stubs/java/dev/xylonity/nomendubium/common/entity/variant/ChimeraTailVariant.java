package dev.xylonity.nomendubium.common.entity.variant;

public enum ChimeraTailVariant implements ChimeraPartVariant {
    SPIKED, STUBBY, CLUBBED, FAN, SPEARED;
    public static ChimeraTailVariant index(int index) { return values()[0]; }
    public int index() { return ordinal(); }
    @Override public ChimeraPartCategory category() { return ChimeraPartCategory.TAIL; }
}
