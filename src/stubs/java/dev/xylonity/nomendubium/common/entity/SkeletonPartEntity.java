package dev.xylonity.nomendubium.common.entity;

import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class SkeletonPartEntity extends Entity {
    public static final int REVIVAL_DURATION = 60;
    private final Map<ChimeraPartCategory, UUID> attachments = new EnumMap<>(ChimeraPartCategory.class);

    public SkeletonPartEntity(EntityType<? extends SkeletonPartEntity> type, Level level) { super(type, level); }
    @Override protected void defineSynchedData() {}
    @Override public void onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor) { super.onSyncedDataUpdated(dataAccessor); }
    @Override protected AABB makeBoundingBox() { return super.makeBoundingBox(); }
    @Override public InteractionResult interact(Player player, InteractionHand hand) { return InteractionResult.PASS; }
    @Override public ItemStack getPickResult() { return ItemStack.EMPTY; }
    @Override protected void readAdditionalSaveData(CompoundTag tag) {}
    @Override protected void addAdditionalSaveData(CompoundTag tag) {}

    public SkeletonPartType getPartType() { return SkeletonPartType.HULKING_BODY; }
    public void setPartType(SkeletonPartType partType) {}
    public void setParentBody(SkeletonPartEntity parent) {}
    public int getRevivalTicks() { return 0; }
    public Vec3 getRevivalPivotOffset() { return Vec3.ZERO; }

    private boolean isReviving() { return false; }
    private void transformIntoChimera(ServerLevel level) {}
    private void refreshBoundingBox() {}
    private void returnFossil(Player player) {}
    private ItemStack fossilStack() { return ItemStack.EMPTY; }
    private SkeletonPartEntity getAttachedPart(ChimeraPartCategory category) { return null; }
    private SkeletonPartEntity getParentBody() { return null; }
    private void moveTo(SkeletonPartEntity parent) {}
    private void playPlaceSound() {}
}
