package com.abysssky.nomendubiumaddon.mixin;

import com.abysssky.nomendubiumaddon.registry.AddonItems;
import dev.xylonity.nomendubium.common.item.fossil.util.FossilCategory;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FossilCategory.class)
public abstract class FossilCategoryMixin {

    @Inject(method = "randomResult", at = @At("HEAD"), cancellable = true, remap = false)
    private void ndAbyssSky$injectAddonFossilRewards(RandomSource random, CallbackInfoReturnable<ItemStack> cir) {
        final FossilCategory self = (FossilCategory) (Object) this;
        if (self == FossilCategory.BODY || self == FossilCategory.HEAD || self == FossilCategory.TAIL) {
            // 5 base variants + 3 addon variants = 8 total -> 3/8 equal chance for addon parts
            if (random.nextInt(8) < 3) {
                final Item item = AddonItems.randomFossilForCategory(self, random);
                if (item != null) {
                    cir.setReturnValue(new ItemStack(item));
                }
            }
        }
    }
}
