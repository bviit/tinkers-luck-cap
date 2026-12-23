package io.github.tinkersluckcap.client;

import io.github.tinkersluckcap.TinkersLuckCap;
import java.util.List;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import slimeknights.tconstruct.library.utils.TinkerUtil;

@Mod.EventBusSubscriber(modid = TinkersLuckCap.MOD_ID, value = Side.CLIENT)
public final class LuckEnchantmentTooltip {
    private LuckEnchantmentTooltip() {
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.isItemEnchanted()) {
            formatLevel(stack, event.getToolTip(), Enchantments.FORTUNE);
            formatLevel(stack, event.getToolTip(), Enchantments.LOOTING);
        }
    }

    private static void formatLevel(ItemStack stack, List<String> tooltip, Enchantment enchantment) {
        int level = EnchantmentHelper.getEnchantmentLevel(enchantment, stack);
        if (level <= enchantment.getMaxLevel()) {
            return;
        }

        // Minecraft emits the untranslated key when the language has no entry for this level.
        String levelKey = "enchantment.level." + level;
        String line = enchantment.getTranslatedName(level);
        if (line.endsWith(" " + levelKey)) {
            int index = tooltip.lastIndexOf(line);
            if (index > 0) {
                String name = line.substring(0, line.length() - levelKey.length());
                tooltip.set(index, name + TinkerUtil.getRomanNumeral(level));
            }
        }
    }
}
