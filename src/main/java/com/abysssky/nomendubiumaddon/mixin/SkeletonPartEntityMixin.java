package com.abysssky.nomendubiumaddon.mixin;

import com.abysssky.nomendubiumaddon.common.AddonChimera;
import com.abysssky.nomendubiumaddon.common.AddonPartType;
import com.abysssky.nomendubiumaddon.common.AddonSkeletonPart;
import com.abysssky.nomendubiumaddon.common.item.AddonFossilItem;
import dev.xylonity.nomendubium.common.advancement.NomenDubiumAdvancements;
import dev.xylonity.nomendubium.common.entity.ChimeraEntity;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import dev.xylonity.nomendubium.common.entity.skeleton.SkeletonPartType;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPaletteVariant;
import dev.xylonity.nomendubium.common.entity.variant.ChimeraPartCategory;
import dev.xylonity.nomendubium.registry.NomenDubiumEntities;
import java.util.Map;
import java.util.UUID;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SkeletonPartEntity.class)
public abstract class SkeletonPartEntityMixin extends Entity implements AddonSkeletonPart {

    @Unique
    private static final EntityDataAccessor<String> ND_ADDON_PART =
        SynchedEntityData.defineId(SkeletonPartEntity.class, EntityDataSerializers.STRING);

    @Shadow(remap = false)
    @Final
    private Map<ChimeraPartCategory, UUID> attachments;

    @Shadow(remap = false)
    public abstract SkeletonPartType getPartType();

    @Shadow(remap = false)
    public abstract void setPartType(@Nullable SkeletonPartType partType);

    @Shadow(remap = false)
    public abstract void setParentBody(SkeletonPartEntity parent);

    @Shadow(remap = false)
    private boolean isReviving() {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private void refreshBoundingBox() {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private void returnFossil(@Nullable Player player) {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private SkeletonPartEntity getAttachedPart(ChimeraPartCategory category) {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private SkeletonPartEntity getParentBody() {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private void playPlaceSound() {
        throw new AssertionError();
    }

    protected SkeletonPartEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void ndAbyssSky$defineSynchedData(CallbackInfo ci) {
        this.entityData.define(ND_ADDON_PART, "");
    }

    @Inject(method = "onSyncedDataUpdated", at = @At("TAIL"))
    private void ndAbyssSky$onSyncedDataUpdated(EntityDataAccessor<?> dataAccessor, CallbackInfo ci) {
        if (ND_ADDON_PART.equals(dataAccessor)) {
            this.refreshBoundingBox();
        }
    }

    @Inject(method = "setPartType", at = @At("HEAD"), remap = false)
    private void ndAbyssSky$clearAddonPartOnVanillaSet(@Nullable SkeletonPartType partType, CallbackInfo ci) {
        this.entityData.set(ND_ADDON_PART, "");
    }

    @Inject(method = "makeBoundingBox", at = @At("HEAD"), cancellable = true)
    private void ndAbyssSky$makeBoundingBox(CallbackInfoReturnable<AABB> cir) {
        final AddonPartType addonPart = this.ndAbyssSky$getAddonPart();
        if (addonPart != null) {
            cir.setReturnValue(addonPart.interactionBox(this.position(), this.getYRot()));
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void ndAbyssSky$addAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        final String part = this.entityData.get(ND_ADDON_PART);
        if (!part.isEmpty()) {
            tag.putString("nd_addon_part", part);
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void ndAbyssSky$readAdditionalSaveData(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("nd_addon_part")) {
            this.entityData.set(ND_ADDON_PART, tag.getString("nd_addon_part"));
            this.refreshBoundingBox();
        }
    }

    @Inject(method = "fossilStack", at = @At("HEAD"), cancellable = true, remap = false)
    private void ndAbyssSky$fossilStack(CallbackInfoReturnable<ItemStack> cir) {
        final AddonPartType addonPart = this.ndAbyssSky$getAddonPart();
        if (addonPart != null) {
            cir.setReturnValue(new ItemStack(addonPart.item()));
        }
    }

    @Inject(method = "moveTo(Ldev/xylonity/nomendubium/common/entity/SkeletonPartEntity;)V", at = @At("HEAD"), cancellable = true, remap = false)
    private void ndAbyssSky$moveToAddonParent(SkeletonPartEntity parent, CallbackInfo ci) {
        final AddonPartType parentAddon = ((AddonSkeletonPart) parent).ndAbyssSky$getAddonPart();
        if (parentAddon == null) {
            return;
        }
        final AddonPartType selfAddon = this.ndAbyssSky$getAddonPart();
        final ChimeraPartCategory myCategory = selfAddon != null ? selfAddon.category() : this.getPartType().category();
        final Vec3 targetPos = parent.position().add(parentAddon.attachmentOffset(myCategory, parent.getYRot()));
        if (targetPos.distanceToSqr(this.position()) > 1.0E-8D) {
            this.setPos(targetPos);
        }
        if (Float.compare(this.getYRot(), parent.getYRot()) != 0) {
            this.setYRot(parent.getYRot());
        }
        if (this.getXRot() != 0.0F) {
            this.setXRot(0.0F);
        }
        ci.cancel();
    }

    @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
    private void ndAbyssSky$interactWithAddonFossil(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        final ItemStack heldItem = player.getItemInHand(hand);
        if (!(heldItem.getItem() instanceof AddonFossilItem addonFossil)) {
            return;
        }

        final AddonPartType heldPart = addonFossil.getPartType();
        if (heldPart.isBody()) {
            return;
        }

        final SkeletonPartEntity body = this.getPartType().isBody() ? (SkeletonPartEntity) (Object) this : this.getParentBody();
        if (body == null) {
            return;
        }

        final AddonSkeletonPart bodyAddon = (AddonSkeletonPart) body;
        if (bodyAddon.ndAbyssSky$isReviving()) {
            cir.setReturnValue(this.level().isClientSide() ? InteractionResult.SUCCESS : InteractionResult.CONSUME);
            return;
        }

        if (this.level().isClientSide()) {
            cir.setReturnValue(InteractionResult.SUCCESS);
            return;
        }

        final boolean attached = bodyAddon.ndAbyssSky$attachOrReplaceAddon(player, heldItem, heldPart);
        cir.setReturnValue(attached ? InteractionResult.CONSUME : InteractionResult.FAIL);
    }

    @Override
    public boolean ndAbyssSky$isReviving() {
        return this.isReviving();
    }

    @Override
    public void ndAbyssSky$returnFossilToPlayer(@Nullable Player player) {
        this.returnFossil(player);
    }

    @Override
    public void ndAbyssSky$playPlaceSound() {
        this.playPlaceSound();
    }

    @Override
    public boolean ndAbyssSky$attachOrReplaceAddon(Player player, ItemStack heldItem, AddonPartType newPart) {
        if (!this.getPartType().isBody() || newPart.isBody() || this.isReviving()) {
            return false;
        }

        final SkeletonPartEntity self = (SkeletonPartEntity) (Object) this;
        final ChimeraPartCategory category = newPart.category();
        final SkeletonPartEntity existing = this.getAttachedPart(category);

        if (existing != null) {
            final AddonSkeletonPart existingAddon = (AddonSkeletonPart) existing;
            existingAddon.ndAbyssSky$returnFossilToPlayer(player);
            existing.setPartType(newPart.fallbackSkeletonType());
            existingAddon.ndAbyssSky$setAddonPart(newPart);
            existing.setParentBody(self);
            existingAddon.ndAbyssSky$playPlaceSound();
        } else {
            final SkeletonPartEntity attachment = new SkeletonPartEntity(NomenDubiumEntities.SKELETON_PART.get(), this.level());
            attachment.setPartType(newPart.fallbackSkeletonType());
            final AddonSkeletonPart attachmentAddon = (AddonSkeletonPart) attachment;
            attachmentAddon.ndAbyssSky$setAddonPart(newPart);
            attachment.setYRot(this.getYRot());
            attachment.setParentBody(self);

            this.attachments.put(category, attachment.getUUID());
            this.level().addFreshEntity(attachment);
            attachmentAddon.ndAbyssSky$playPlaceSound();
        }

        if (!player.getAbilities().instabuild) {
            heldItem.shrink(1);
        }

        if (this.getAttachedPart(ChimeraPartCategory.HEAD) != null && this.getAttachedPart(ChimeraPartCategory.TAIL) != null) {
            NomenDubiumAdvancements.award(player, NomenDubiumAdvancements.ASSEMBLE_SKELETON);
        }

        return true;
    }

    @Redirect(
        method = "transformIntoChimera",
        at = @At(
            value = "INVOKE",
            target = "Ldev/xylonity/nomendubium/common/entity/ChimeraEntity;setPaletteVariant(Ldev/xylonity/nomendubium/common/entity/variant/ChimeraPaletteVariant;)V"
        ),
        remap = false
    )
    private void ndAbyssSky$copyAddonPartsOnRevive(ChimeraEntity chimera, ChimeraPaletteVariant palette) {
        chimera.setPaletteVariant(palette);

        final AddonChimera addonChimera = (AddonChimera) chimera;
        addonChimera.ndAbyssSky$setAddonBody(this.ndAbyssSky$getAddonPart());

        final SkeletonPartEntity head = this.getAttachedPart(ChimeraPartCategory.HEAD);
        if (head != null) {
            addonChimera.ndAbyssSky$setAddonHead(((AddonSkeletonPart) head).ndAbyssSky$getAddonPart());
        }

        final SkeletonPartEntity tail = this.getAttachedPart(ChimeraPartCategory.TAIL);
        if (tail != null) {
            addonChimera.ndAbyssSky$setAddonTail(((AddonSkeletonPart) tail).ndAbyssSky$getAddonPart());
        }
    }

    @Override
    @Nullable
    public AddonPartType ndAbyssSky$getAddonPart() {
        return AddonPartType.byId(this.entityData.get(ND_ADDON_PART));
    }

    @Override
    public void ndAbyssSky$setAddonPart(@Nullable AddonPartType part) {
        this.entityData.set(ND_ADDON_PART, part == null ? "" : part.id());
        this.refreshBoundingBox();
    }

    @Override
    public boolean ndAbyssSky$hasAddonPart() {
        return !this.entityData.get(ND_ADDON_PART).isEmpty();
    }
}
