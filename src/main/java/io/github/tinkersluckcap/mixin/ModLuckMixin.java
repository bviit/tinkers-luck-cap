package io.github.tinkersluckcap.mixin;

import io.github.tinkersluckcap.TinkersLuckCap;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import slimeknights.tconstruct.tools.modifiers.ModLuck;

@Mixin(value = ModLuck.class, remap = false)
abstract class ModLuckMixin {
    @Shadow @Final private ModLuck.LuckAspect aspect;

    @ModifyConstant(method = "<init>()V", constant = @Constant(intValue = 3, ordinal = 0), require = 1, allow = 1)
    private static int tinkersluckcap$traitLimit(int original) {
        return TinkersLuckCap.getInitialLuckLimit(original);
    }

    @ModifyArg(method = "applyEnchantments", at = @At(value = "INVOKE", target = "Ljava/lang/Math;min(II)I"),
        index = 1, require = 1, allow = 1)
    private int tinkersluckcap$enchantmentLimit(int original) {
        // TMM can replace the limit after this modifier has been constructed.
        MultiAspectAccessor luckAspect = (MultiAspectAccessor) aspect;
        LevelAspectAccessor levelAspect = (LevelAspectAccessor) luckAspect.tinkersluckcap$getLevelAspect();
        return levelAspect.tinkersluckcap$getMaxLevel();
    }

    // ToolBuilder clamps each increment to the vanilla maximum. Its callers here
    // loop until the level increases, so bypass that clamp only for Luck.
    @Redirect(method = "applyEnchantments", at = @At(value = "INVOKE",
        target = "Lslimeknights/tconstruct/library/utils/ToolBuilder;addEnchantment(Lnet/minecraft/nbt/NBTTagCompound;Lnet/minecraft/enchantment/Enchantment;)V"),
        require = 2, allow = 2)
    private void tinkersluckcap$incrementLuckEnchantment(NBTTagCompound root, Enchantment enchantment) {
        NBTTagList enchantments = root.getTagList("ench", 10);
        short id = (short) Enchantment.getEnchantmentID(enchantment);
        for (int index = 0; index < enchantments.tagCount(); index++) {
            NBTTagCompound entry = enchantments.getCompoundTagAt(index);
            if (entry.getShort("id") == id) {
                entry.setShort("lvl", (short) (entry.getShort("lvl") + 1));
                return;
            }
        }
        NBTTagCompound entry = new NBTTagCompound();
        entry.setShort("id", id);
        entry.setShort("lvl", (short) 1);
        enchantments.appendTag(entry);
        root.setTag("ench", enchantments);
    }
}
