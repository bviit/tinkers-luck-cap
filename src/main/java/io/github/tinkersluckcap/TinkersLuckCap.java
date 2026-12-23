package io.github.tinkersluckcap;

import java.io.File;
import java.util.Collections;
import java.util.List;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.Mod;
import zone.rong.mixinbooter.ILateMixinLoader;

@Mod(modid = TinkersLuckCap.MOD_ID, name = "Tinkers Luck Cap", version = "1.0.0",
    acceptedMinecraftVersions = "[1.12.2]",
    dependencies = "required-after:mixinbooter@[10.7,);required-after:tconstruct@[1.12.2-2.13.0.183,)")
public final class TinkersLuckCap implements ILateMixinLoader {
    public static final String MOD_ID = "tinkersluckcap";

    @Override
    public List<String> getMixinConfigs() {
        return Collections.singletonList("mixins.tinkersluckcap.json");
    }

    public static int getMaxLuckLevel() {
        return Settings.MAX_LUCK_LEVEL;
    }

    public static int getInitialLuckLimit(int vanillaLimit) {
        return Loader.isModLoaded("tconmodmod") ? vanillaLimit : getMaxLuckLevel();
    }

    private static final class Settings {
        private static final int MAX_LUCK_LEVEL = load();

        private static int load() {
            Configuration config = new Configuration(new File(Loader.instance().getConfigDir(), MOD_ID + ".cfg"));
            config.load();
            int level = config.getInt("maxLuckLevel", Configuration.CATEGORY_GENERAL, 3, 1, 255,
                "Maximum Luck modifier level for Fortune and Looting. Restart after changing.");
            if (config.hasChanged()) {
                config.save();
            }
            return level;
        }
    }
}
