package com.abysssky.nomendubiumaddon.mixin;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import com.abysssky.nomendubiumaddon.common.AddonPartType;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChimeraEntity.class)
public abstract class ChimeraEntityMixin extends TamableAnimal implements AddonChimera {

    @Unique
    private static final EntityDataAccessor<String> ND_ADDON_BODY =
        SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique
    private static final EntityDataAccessor<String> ND_ADDON_HEAD =
        SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique
    private static final EntityDataAccessor<String> ND_ADDON_TAIL =
        SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.STRING);
    @Unique
    private static final EntityDataAccessor<Boolean> ND_ADDON_ATTACKING =
        SynchedEntityData.defineId(ChimeraEntity.class, EntityDataSerializers.BOOLEAN);

    @Unique private static final int ND_ATTACK_DURATION = 10;

    @Unique private float ndAbyssSky$attackAnim;
    @Unique private float ndAbyssSky$attackAnimO;
    @Unique private int ndAbyssSky$attackStartTick;
    @Unique private int ndAbyssSky$attackEndTick;
    @Unique private int ndAbyssSky$nextAttackTick;
    @Unique private boolean ndAbyssSky$attackDamageApplied;

    @Unique private float ndAbyssSky$flightAnim;
    @Unique private float ndAbyssSky$flightAnimO;
    @Unique private float ndAbyssSky$swimAnim;
    @Unique private float ndAbyssSky$swimAnimO;

    @Shadow(remap = false)
    private float playerJumpPendingScale;

    @Shadow(remap = false)
    private void applyBodyAttributes() {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private void applyCombatAttributes() {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private void setAttributeBase(Attribute attribute, double value) {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    public abstract boolean isChimeraAlly(Entity entity);

    protected ChimeraEntityMixin(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void ndAbyssSky$defineSynchedData(CallbackInfo ci) {
        this.entityData.define(ND_ADDON_BODY, "");
        this.entityData.define(ND_ADDON_HEAD, "");
        this.entityData.define(ND_ADDON_TAIL, "");
        this.entityData.define(ND_ADDON_ATTACKING, false);
    }

    @Inject(method = "onSyncedDataUpdated", at = @At("TAIL"))
    private void ndAbyssSky$onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor, CallbackInfo ci) {
        if (ND_ADDON_BODY.equals(dataAccessor)) {
            this.applyBodyAttributes();
            this.refreshDimensions();
        } else if (ND_ADDON_HEAD.equals(dataAccessor) || ND_ADDON_TAIL.equals(dataAccessor)) {
            this.applyCombatAttributes();
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void ndAbyssSky$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        final String body = this.entityData.get(ND_ADDON_BODY);
        final String head = this.entityData.get(ND_ADDON_HEAD);
        final String tail = this.entityData.get(ND_ADDON_TAIL);
        if (!body.isEmpty()) tag.putString("nd_addon_body", body);
        if (!head.isEmpty()) tag.putString("nd_addon_head", head);
        if (!tail.isEmpty()) tag.putString("nd_addon_tail", tail);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void ndAbyssSky$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("nd_addon_body")) {
            this.entityData.set(ND_ADDON_BODY, tag.getString("nd_addon_body"));
        }
        if (tag.contains("nd_addon_head")) {
            this.entityData.set(ND_ADDON_HEAD, tag.getString("nd_addon_head"));
        }
        if (tag.contains("nd_addon_tail")) {
            this.entityData.set(ND_ADDON_TAIL, tag.getString("nd_addon_tail"));
        }
        if (this.ndAbyssSky$hasAnyAddonPart()) {
            this.applyBodyAttributes();
            this.applyCombatAttributes();
            this.refreshDimensions();
        }
    }

    @Inject(method = "getDimensions", at = @At("HEAD"), cancellable = true)
    private void ndAbyssSky$getDimensions(Pose pose, CallbackInfoReturnable<EntityDimensions> cir) {
        final AddonPartType body = this.ndAbyssSky$getAddonBody();
        if (body != null) {
            cir.setReturnValue(body.entityDimensions());
        }
    }

    @Inject(method = "applyBodyAttributes", at = @At("TAIL"), remap = false)
    private void ndAbyssSky$applyBodyAttributes(CallbackInfo ci) {
        final AddonPartType body = this.ndAbyssSky$getAddonBody();
        if (body == null) {
            return;
        }
        switch (body) {
            case MOSASAURUS_BODY -> {
                this.setAttributeBase(Attributes.MOVEMENT_SPEED, 0.24D);
                this.setAttributeBase(Attributes.ARMOR, 8.0D);
                this.setAttributeBase(Attributes.KNOCKBACK_RESISTANCE, 0.65D);
                this.setAttributeBase(Attributes.JUMP_STRENGTH, 0.50D);
                this.setMaxUpStep(1.0F);
            }
            case MEGALODON_BODY -> {
                this.setAttributeBase(Attributes.MOVEMENT_SPEED, 0.19D);
                this.setAttributeBase(Attributes.ARMOR, 10.0D);
                this.setAttributeBase(Attributes.KNOCKBACK_RESISTANCE, 0.85D);
                this.setAttributeBase(Attributes.JUMP_STRENGTH, 0.42D);
                this.setMaxUpStep(1.0F);
            }
            case QUETZALCOATLUS_BODY -> {
                this.setAttributeBase(Attributes.MOVEMENT_SPEED, 0.32D);
                this.setAttributeBase(Attributes.ARMOR, 4.0D);
                this.setAttributeBase(Attributes.KNOCKBACK_RESISTANCE, 0.25D);
                this.setAttributeBase(Attributes.JUMP_STRENGTH, 0.85D);
                this.setMaxUpStep(1.25F);
            }
            default -> {}
        }
        this.applyCombatAttributes();
    }

    @Inject(method = "applyCombatAttributes", at = @At("TAIL"), remap = false)
    private void ndAbyssSky$applyCombatAttributes(CallbackInfo ci) {
        final AddonPartType head = this.ndAbyssSky$getAddonHead();
        final AddonPartType tail = this.ndAbyssSky$getAddonTail();
        if (head == null && tail == null) {
            return;
        }

        double damage = this.getAttributeBaseValue(Attributes.ATTACK_DAMAGE);
        double knockback = this.getAttributeBaseValue(Attributes.ATTACK_KNOCKBACK);

        if (head != null) {
            switch (head) {
                case MOSASAURUS_HEAD -> damage = 11.0D;
                case MEGALODON_HEAD -> {
                    damage = 14.0D;
                    knockback += 0.6D;
                }
                case QUETZALCOATLUS_HEAD -> {
                    damage = 10.5D;
                    knockback += 0.8D;
                }
                default -> {}
            }
        }

        if (tail != null) {
            switch (tail) {
                case MOSASAURUS_TAIL -> damage += 1.5D;
                case MEGALODON_TAIL -> damage += 2.5D;
                case QUETZALCOATLUS_TAIL -> damage += 1.0D;
                default -> {}
            }
        }

        this.setAttributeBase(Attributes.ATTACK_DAMAGE, damage);
        this.setAttributeBase(Attributes.ATTACK_KNOCKBACK, knockback);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void ndAbyssSky$tick(CallbackInfo ci) {
        this.ndAbyssSky$tickAnimations();

        final AddonPartType body = this.ndAbyssSky$getAddonBody();
        if (body == AddonPartType.MOSASAURUS_BODY || body == AddonPartType.MEGALODON_BODY) {
            this.setAirSupply(this.getMaxAirSupply());
            if (!this.level().isClientSide() && this.isInWater() && this.getControllingPassenger() instanceof Player rider) {
                rider.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 40, 0, true, false, false));
                rider.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 40, 0, true, false, false));
            }
        }

        if (!this.level().isClientSide()) {
            this.ndAbyssSky$tickAddonAttack();
        }
    }

    @Unique
    private void ndAbyssSky$tickAnimations() {
        this.ndAbyssSky$flightAnimO = this.ndAbyssSky$flightAnim;
        final float flightTarget = (!this.onGround() && !this.isInWater()) ? 1.0F : 0.0F;
        this.ndAbyssSky$flightAnim += Mth.clamp(flightTarget - this.ndAbyssSky$flightAnim, -0.15F, 0.22F);

        this.ndAbyssSky$swimAnimO = this.ndAbyssSky$swimAnim;
        final float swimTarget = this.isInWater() ? 1.0F : 0.0F;
        this.ndAbyssSky$swimAnim += Mth.clamp(swimTarget - this.ndAbyssSky$swimAnim, -0.12F, 0.16F);

        if (!this.entityData.get(ND_ADDON_ATTACKING)) {
            this.ndAbyssSky$attackAnim = 0.0F;
            this.ndAbyssSky$attackAnimO = 0.0F;
        } else {
            this.ndAbyssSky$attackAnimO = this.ndAbyssSky$attackAnim;
            this.ndAbyssSky$attackAnim = Math.min(this.ndAbyssSky$attackAnim + 1.0F, ND_ATTACK_DURATION);
        }
    }

    @Inject(method = "tickRidden", at = @At("TAIL"))
    private void ndAbyssSky$tickRidden(Player player, Vec3 travelVector, CallbackInfo ci) {
        final AddonPartType body = this.ndAbyssSky$getAddonBody();
        final AddonPartType head = this.ndAbyssSky$getAddonHead();
        final AddonPartType tail = this.ndAbyssSky$getAddonTail();

        // Quetzalcoatlus flight, gliding & midair wing-flap boost
        if (body == AddonPartType.QUETZALCOATLUS_BODY) {
            if (!this.onGround() && !this.isInWater()) {
                Vec3 motion = this.getDeltaMovement();
                if (motion.y < -0.13D) {
                    final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
                    final double glideBoost = travelVector.z > 0.0D ? 0.045D : 0.015D;
                    motion = new Vec3(
                        motion.x - Mth.sin(yawRad) * glideBoost,
                        -0.13D,
                        motion.z + Mth.cos(yawRad) * glideBoost
                    );
                    this.setDeltaMovement(motion);
                }

                if (this.isControlledByLocalInstance() && this.playerJumpPendingScale > 0.0F) {
                    final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
                    final double lift = 0.42D + 0.36D * this.playerJumpPendingScale;
                    final double forward = 0.28D + 0.22D * this.playerJumpPendingScale;
                    this.setDeltaMovement(
                        motion.x - Mth.sin(yawRad) * forward,
                        lift,
                        motion.z + Mth.cos(yawRad) * forward
                    );
                    this.hasImpulse = true;
                    this.playerJumpPendingScale = 0.0F;
                    this.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.85F, 1.15F);
                }
            }
        } else if (tail == AddonPartType.QUETZALCOATLUS_TAIL && !this.onGround() && !this.isInWater()) {
            final Vec3 motion = this.getDeltaMovement();
            if (motion.y < -0.22D) {
                this.setDeltaMovement(motion.x, -0.22D, motion.z);
            }
        }

        // Smooth 3D underwater pitch steering & aquatic breach leap for Mosasaurus & Megalodon
        if ((body == AddonPartType.MOSASAURUS_BODY || body == AddonPartType.MEGALODON_BODY) && this.isInWater()) {
            final Vec3 motion = this.getDeltaMovement();
            double targetY = motion.y;
            if (travelVector.z > 0.0D) {
                final float pitchRad = player.getXRot() * Mth.DEG_TO_RAD;
                final double verticalSpeed = body == AddonPartType.MEGALODON_BODY ? 0.34D : 0.28D;
                targetY = Mth.lerp(0.35D, motion.y, -Mth.sin(pitchRad) * verticalSpeed);
            } else {
                targetY = motion.y * 0.82D;
            }

            if (this.isControlledByLocalInstance() && this.playerJumpPendingScale > 0.0F) {
                targetY = Math.max(targetY, 0.55D + 0.25D * this.playerJumpPendingScale);
                this.playerJumpPendingScale = 0.0F;
                this.hasImpulse = true;
            }
            this.setDeltaMovement(motion.x, targetY, motion.z);
        }

        // Mounted Mosasaurus Snap Lunge forward impulse
        if (this.entityData.get(ND_ADDON_ATTACKING) && head == AddonPartType.MOSASAURUS_HEAD) {
            final float progress = Mth.clamp(this.ndAbyssSky$attackAnim / (float) ND_ATTACK_DURATION, 0.0F, 1.0F);
            final double lunge = (this.isInWater() ? 0.65D : 0.36D) * Mth.sin(progress * Mth.PI);
            final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
            final Vec3 motion = this.getDeltaMovement();
            this.setDeltaMovement(-Mth.sin(yawRad) * lunge, motion.y, Mth.cos(yawRad) * lunge);
            this.hasImpulse = true;
        }
    }

    @Inject(method = "travel", at = @At("TAIL"))
    private void ndAbyssSky$travel(Vec3 travelVector, CallbackInfo ci) {
        if (!this.isInWater()) {
            return;
        }
        final AddonPartType body = this.ndAbyssSky$getAddonBody();
        final AddonPartType tail = this.ndAbyssSky$getAddonTail();

        double horizontalBoost = 1.0D;
        if (body == AddonPartType.MOSASAURUS_BODY) {
            horizontalBoost = 1.24D;
        } else if (body == AddonPartType.MEGALODON_BODY) {
            horizontalBoost = 1.32D;
        }

        if (tail == AddonPartType.MOSASAURUS_TAIL) {
            horizontalBoost += 0.08D;
        } else if (tail == AddonPartType.MEGALODON_TAIL) {
            horizontalBoost += 0.12D;
        }

        if (horizontalBoost > 1.0D) {
            final Vec3 motion = this.getDeltaMovement();
            final double maxHorizontal = body == AddonPartType.MEGALODON_BODY ? 0.68D : 0.58D;
            double nx = Mth.clamp(motion.x * horizontalBoost, -maxHorizontal, maxHorizontal);
            double nz = Mth.clamp(motion.z * horizontalBoost, -maxHorizontal, maxHorizontal);
            this.setDeltaMovement(nx, motion.y, nz);
        }
    }

    @Inject(method = "getWaterSlowDown", at = @At("HEAD"), cancellable = true)
    private void ndAbyssSky$getWaterSlowDown(CallbackInfoReturnable<Float> cir) {
        final AddonPartType body = this.ndAbyssSky$getAddonBody();
        final AddonPartType tail = this.ndAbyssSky$getAddonTail();
        if (body == AddonPartType.MEGALODON_BODY) {
            cir.setReturnValue(0.975F);
        } else if (body == AddonPartType.MOSASAURUS_BODY) {
            cir.setReturnValue(0.965F);
        } else if (tail == AddonPartType.MEGALODON_TAIL || tail == AddonPartType.MOSASAURUS_TAIL) {
            cir.setReturnValue(0.935F);
        }
    }

    @Inject(method = "calculateFallDamage", at = @At("HEAD"), cancellable = true)
    private void ndAbyssSky$calculateFallDamage(float fallDistance, float damageMultiplier, CallbackInfoReturnable<Integer> cir) {
        final AddonPartType body = this.ndAbyssSky$getAddonBody();
        final AddonPartType tail = this.ndAbyssSky$getAddonTail();
        if (body == AddonPartType.QUETZALCOATLUS_BODY || tail == AddonPartType.QUETZALCOATLUS_TAIL) {
            cir.setReturnValue(0);
        }
    }

    @Inject(method = "tryUseMountedHeadAbility", at = @At("HEAD"), cancellable = true, remap = false)
    private void ndAbyssSky$tryUseMountedHeadAbility(CallbackInfo ci) {
        final AddonPartType head = this.ndAbyssSky$getAddonHead();
        if (head == null) {
            return;
        }
        ci.cancel();
        if (this.tickCount < this.ndAbyssSky$nextAttackTick || this.entityData.get(ND_ADDON_ATTACKING)) {
            return;
        }
        this.entityData.set(ND_ADDON_ATTACKING, true);
        this.ndAbyssSky$attackStartTick = this.tickCount;
        this.ndAbyssSky$attackEndTick = this.tickCount + ND_ATTACK_DURATION;
        this.ndAbyssSky$nextAttackTick = this.tickCount + (head == AddonPartType.MEGALODON_HEAD ? 18 : 14);
        this.ndAbyssSky$attackDamageApplied = false;
    }

    @Unique
    private void ndAbyssSky$tickAddonAttack() {
        if (!this.entityData.get(ND_ADDON_ATTACKING)) {
            return;
        }
        final AddonPartType head = this.ndAbyssSky$getAddonHead();
        if (!(this.getControllingPassenger() instanceof Player) || head == null || this.tickCount >= this.ndAbyssSky$attackEndTick) {
            this.entityData.set(ND_ADDON_ATTACKING, false);
            this.ndAbyssSky$attackDamageApplied = false;
            return;
        }

        if (!this.ndAbyssSky$attackDamageApplied && this.tickCount >= this.ndAbyssSky$attackStartTick + 5) {
            this.ndAbyssSky$attackDamageApplied = true;
            this.ndAbyssSky$performAddonHeadAttack(head);
        }
    }

    @Unique
    private void ndAbyssSky$performAddonHeadAttack(AddonPartType head) {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        final float yawRad = this.getYRot() * Mth.DEG_TO_RAD;
        final Vec3 forward = new Vec3(-Mth.sin(yawRad), 0.0D, Mth.cos(yawRad));
        final double reach = switch (head) {
            case QUETZALCOATLUS_HEAD -> 4.2D;
            case MEGALODON_HEAD -> 3.0D;
            default -> 3.2D;
        };
        final double width = head == AddonPartType.MEGALODON_HEAD ? 1.25D : 0.85D;
        final AABB hitbox = this.getBoundingBox().expandTowards(forward.scale(reach)).inflate(width, 0.75D, width);

        for (final LivingEntity target : serverLevel.getEntitiesOfClass(LivingEntity.class, hitbox, entity ->
            !this.isChimeraAlly(entity) && !this.hasPassenger(entity)
                && forward.dot(entity.position().subtract(this.position()).multiply(1.0D, 0.0D, 1.0D)) > 0.0D
        )) {
            ((ChimeraEntity) (Object) this).doHurtTarget(target);
        }

        switch (head) {
            case MEGALODON_HEAD -> this.playSound(SoundEvents.RAVAGER_ATTACK, 1.15F, 0.65F);
            case MOSASAURUS_HEAD -> this.playSound(SoundEvents.PHANTOM_BITE, 1.1F, 0.72F);
            case QUETZALCOATLUS_HEAD -> this.playSound(SoundEvents.TRIDENT_THROW, 1.0F, 1.25F);
            default -> {}
        }
    }

    @Inject(method = "doHurtTarget", at = @At("RETURN"))
    private void ndAbyssSky$doHurtTarget(Entity target, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue() || !(target instanceof LivingEntity living)) {
            return;
        }

        final AddonPartType head = this.ndAbyssSky$getAddonHead();
        final AddonPartType tail = this.ndAbyssSky$getAddonTail();

        if (head == AddonPartType.MEGALODON_HEAD) {
            living.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0), this);
            this.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 60, 0), this);
        } else if (head == AddonPartType.QUETZALCOATLUS_HEAD) {
            living.knockback(1.1D, this.getX() - living.getX(), this.getZ() - living.getZ());
        }

        if (tail == AddonPartType.MOSASAURUS_TAIL && this.isInWater() && this.level() instanceof ServerLevel serverLevel) {
            final AABB splashArea = living.getBoundingBox().inflate(3.5D, 1.5D, 3.5D);
            final float sweepDamage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.4F;
            for (final LivingEntity nearby : serverLevel.getEntitiesOfClass(LivingEntity.class, splashArea, entity ->
                entity != this && entity != living && !this.isChimeraAlly(entity)
            )) {
                nearby.hurt(serverLevel.damageSources().mobAttack(this), sweepDamage);
            }
        }
    }

    @Override
    @Nullable
    public AddonPartType ndAbyssSky$getAddonBody() {
        return AddonPartType.byId(this.entityData.get(ND_ADDON_BODY));
    }

    @Override
    public void ndAbyssSky$setAddonBody(@Nullable AddonPartType part) {
        this.entityData.set(ND_ADDON_BODY, part == null ? "" : part.id());
        this.applyBodyAttributes();
        this.refreshDimensions();
    }

    @Override
    @Nullable
    public AddonPartType ndAbyssSky$getAddonHead() {
        return AddonPartType.byId(this.entityData.get(ND_ADDON_HEAD));
    }

    @Override
    public void ndAbyssSky$setAddonHead(@Nullable AddonPartType part) {
        this.entityData.set(ND_ADDON_HEAD, part == null ? "" : part.id());
        this.applyCombatAttributes();
    }

    @Override
    @Nullable
    public AddonPartType ndAbyssSky$getAddonTail() {
        return AddonPartType.byId(this.entityData.get(ND_ADDON_TAIL));
    }

    @Override
    public void ndAbyssSky$setAddonTail(@Nullable AddonPartType part) {
        this.entityData.set(ND_ADDON_TAIL, part == null ? "" : part.id());
        this.applyCombatAttributes();
    }

    @Override
    public boolean ndAbyssSky$hasAnyAddonPart() {
        return !this.entityData.get(ND_ADDON_BODY).isEmpty()
            || !this.entityData.get(ND_ADDON_HEAD).isEmpty()
            || !this.entityData.get(ND_ADDON_TAIL).isEmpty();
    }

    @Override
    public float ndAbyssSky$getAddonAttackProgress(float partialTick) {
        return Mth.lerp(partialTick, this.ndAbyssSky$attackAnimO, this.ndAbyssSky$attackAnim) / (float) ND_ATTACK_DURATION;
    }

    @Override
    public float ndAbyssSky$getFlightAnimation(float partialTick) {
        return Mth.lerp(partialTick, this.ndAbyssSky$flightAnimO, this.ndAbyssSky$flightAnim);
    }

    @Override
    public float ndAbyssSky$getSwimAnimation(float partialTick) {
        return Mth.lerp(partialTick, this.ndAbyssSky$swimAnimO, this.ndAbyssSky$swimAnim);
    }
}
