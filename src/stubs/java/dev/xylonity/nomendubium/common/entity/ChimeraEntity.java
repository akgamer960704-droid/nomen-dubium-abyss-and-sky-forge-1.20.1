package dev.xylonity.nomendubium.common.entity;

import dev.xylonity.nomendubium.common.entity.variant.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class ChimeraEntity extends TamableAnimal implements PlayerRideableJumping {
    private float playerJumpPendingScale;

    public ChimeraEntity(EntityType<? extends ChimeraEntity> type, Level level) { super(type, level); }
    @Override protected void defineSynchedData() { super.defineSynchedData(); }
    @Override public void onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor) { super.onSyncedDataUpdated(dataAccessor); }
    @Override public void tick() { super.tick(); }
    @Override public EntityDimensions getDimensions(Pose pose) { return super.getDimensions(pose); }
    @Override public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) { return null; }
    @Override protected void tickRidden(Player player, Vec3 travelVector) { super.tickRidden(player, travelVector); }
    @Override public void travel(Vec3 travelVector) { super.travel(travelVector); }
    @Override protected float getWaterSlowDown() { return super.getWaterSlowDown(); }
    @Override protected int calculateFallDamage(float fallDistance, float damageMultiplier) { return super.calculateFallDamage(fallDistance, damageMultiplier); }
    @Override public boolean doHurtTarget(Entity target) { return super.doHurtTarget(target); }
    @Override public void readAdditionalSaveData(CompoundTag tag) { super.readAdditionalSaveData(tag); }
    @Override public void addAdditionalSaveData(CompoundTag tag) { super.addAdditionalSaveData(tag); }
    @Override public void onPlayerJump(int jumpPower) {}
    @Override public boolean canJump() { return false; }
    @Override public void handleStartJump(int jumpPower) {}
    @Override public void handleStopJump() {}

    public float getSitAnimation(float partialTick) { return 0; }
    public float getJumpAnimation(float partialTick) { return 0; }
    public float getRoarAnimation(float partialTick) { return 0; }
    public float getShieldChargeAnimation(float partialTick) { return 0; }
    public float getCrunchingBiteProgress(float partialTick) { return 0; }
    public float getSnortingExtractionProgress(float partialTick) { return 0; }
    public float getBeakedPeckProgress(float partialTick) { return 0; }
    public boolean isChimeraAlly(Entity entity) { return false; }
    public ChimeraBodyVariant getBodyVariant() { return ChimeraBodyVariant.HULKING; }
    public void setBodyVariant(ChimeraBodyVariant variant) {}
    public ChimeraHeadVariant getHeadVariant() { return ChimeraHeadVariant.CRUNCHING; }
    public void setHeadVariant(ChimeraHeadVariant variant) {}
    public ChimeraTailVariant getTailVariant() { return ChimeraTailVariant.SPIKED; }
    public void setTailVariant(ChimeraTailVariant variant) {}
    public ChimeraBackVariant getBackVariant() { return ChimeraBackVariant.NONE; }
    public void setBackVariant(ChimeraBackVariant variant) {}
    public ChimeraPaletteVariant getPaletteVariant() { return ChimeraPaletteVariant.NORMAL; }
    public void setPaletteVariant(ChimeraPaletteVariant variant) {}
    public boolean isHostile() { return false; }

    private void tryUseMountedHeadAbility() {}
    private void applyBodyAttributes() {}
    private void applyCombatAttributes() {}
    private void setAttributeBase(Attribute attribute, double value) {}
}
