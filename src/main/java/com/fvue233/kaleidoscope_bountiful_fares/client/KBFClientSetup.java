package com.fvue233.kaleidoscope_bountiful_fares.client;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFItems;
import net.hecco.bountifulfares.definition.block.entity.DyeableBlockEntity;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.FastColor.ARGB32;
import net.minecraft.world.item.component.DyedItemColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(modid = KaleidoscopeBountifulFares.MODID, value = Dist.CLIENT)
public class KBFClientSetup {
    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((stack, tintIndex) -> {
            DyedItemColor color = stack.get(DataComponents.DYED_COLOR);
            if (color != null && tintIndex == 0) {
                return ARGB32.opaque(color.rgb());
            }
            return DyeableBlockEntity.DEFAULT_COLOR;
        }, KBFItems.CERAMIC_KITCHEN_KNIFE.get());
    }
}
