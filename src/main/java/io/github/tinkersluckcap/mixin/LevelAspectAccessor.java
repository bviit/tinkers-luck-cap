package io.github.tinkersluckcap.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;

@Mixin(value = ModifierAspect.LevelAspect.class, remap = false)
public interface LevelAspectAccessor {
    @Accessor("maxLevel")
    int tinkersluckcap$getMaxLevel();
}
