package io.github.tinkersluckcap.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import slimeknights.tconstruct.library.modifiers.ModifierAspect;

@Mixin(value = ModifierAspect.MultiAspect.class, remap = false)
public interface MultiAspectAccessor {
    @Accessor("levelAspect")
    ModifierAspect.LevelAspect tinkersluckcap$getLevelAspect();
}
