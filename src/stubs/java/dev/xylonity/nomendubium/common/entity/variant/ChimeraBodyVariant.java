package dev.xylonity.nomendubium.common.entity.variant;

public enum ChimeraBodyVariant implements ChimeraPartVariant {
    HULKING, SHELLED, AVIAN, LANKY, PUFFY;
    public static ChimeraBodyVariant index(int index) { return values()[0]; }
    public int index() { return ordinal(); }
    @Override public ChimeraPartCategory category() { return ChimeraPartCategory.BODY; }
}
