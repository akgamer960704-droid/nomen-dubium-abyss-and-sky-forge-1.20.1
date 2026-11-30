package com.abysssky.nomendubiumaddon.common.item;

import com.abysssky.nomendubiumaddon.common.AddonPartType;
import com.abysssky.nomendubiumaddon.common.AddonSkeletonPart;
import dev.xylonity.nomendubium.common.entity.SkeletonPartEntity;
import dev.xylonity.nomendubium.registry.NomenDubiumEntities;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class AddonFossilItem extends Item {

    private final AddonPartType partType;

    public AddonFossilItem(AddonPartType partType, Properties properties) {
        super(properties);
        this.partType = partType;
    }

    public AddonPartType getPartType() {
        return this.partType;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!this.partType.isBody() || context.getClickedFace() != Direction.UP) {
            return InteractionResult.FAIL;
        }

        final Level level = context.getLevel();
        final BlockPlaceContext placeContext = new BlockPlaceContext(context);
        final Vec3 position = Vec3.atBottomCenterOf(placeContext.getClickedPos());
        final SkeletonPartEntity skeleton = new SkeletonPartEntity(NomenDubiumEntities.SKELETON_PART.get(), level);

        skeleton.setPartType(this.partType.fallbackSkeletonType());
        ((AddonSkeletonPart) skeleton).ndAbyssSky$setAddonPart(this.partType);

        float yaw = Mth.wrapDegrees(context.getRotation());
        if (context.isSecondaryUseActive()) {
            yaw = Math.round(yaw / 90.0F) * 90.0F;
        }

        skeleton.moveTo(position.x(), position.y(), position.z(), yaw, 0.0F);
        if (!level.noCollision(skeleton, skeleton.getBoundingBox())) {
            return InteractionResult.FAIL;
        }

        if (!level.isClientSide()) {
            level.addFreshEntity(skeleton);
            level.playSound(null, position.x(), position.y(), position.z(), SoundEvents.BONE_BLOCK_PLACE, SoundSource.BLOCKS, 0.9F, 0.9F + level.getRandom().nextFloat() * 0.2F);
            if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
            return InteractionResult.CONSUME;
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable(this.getDescriptionId() + ".tooltip").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.nd_abyss_sky.category." + this.partType.category().serializedName()).withStyle(ChatFormatting.DARK_AQUA));
        super.appendHoverText(stack, level, tooltip, flag);
    }
}
