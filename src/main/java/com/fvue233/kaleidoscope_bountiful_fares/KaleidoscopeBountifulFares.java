package com.fvue233.kaleidoscope_bountiful_fares;

import com.fvue233.kaleidoscope_bountiful_fares.config.KBFCommonConfig;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFBlocks;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFCreativeTabs;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFItems;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFPlate;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFRecipes;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFTeacups;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(KaleidoscopeBountifulFares.MODID)
public class KaleidoscopeBountifulFares {
    public static final String MODID = "kaleidoscope_bountiful_fares";
    public static final Logger LOGGER = LogUtils.getLogger();

    public KaleidoscopeBountifulFares(IEventBus modEventBus, ModContainer modContainer) {
        KBFTeacups.register(modEventBus);
        KBFBlocks.register(modEventBus);
        KBFPlate.init();
        KBFRecipes.register(modEventBus);
        KBFCreativeTabs.register(modEventBus);
        KBFItems.register(modEventBus);
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, KBFCommonConfig.SPEC);
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }
}
