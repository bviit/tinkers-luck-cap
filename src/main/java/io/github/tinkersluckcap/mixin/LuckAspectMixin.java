package io.github.tinkersluckcap.mixin;

import io.github.tinkersluckcap.TinkersLuckCap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import slimeknights.tconstruct.tools.modifiers.ModLuck;

@Mixin(value = ModLuck.LuckAspect.class, remap = false)
abstract class LuckAspectMixin {
    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 3), require = 1, allow = 1)
    private static int tinkersluckcap$progressLimit(int original) {
        return TinkersLuckCap.getInitialLuckLimit(original);
    }
}
