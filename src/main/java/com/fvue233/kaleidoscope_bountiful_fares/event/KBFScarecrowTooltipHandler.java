package com.fvue233.kaleidoscope_bountiful_fares.event;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFBlockTags;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber(modid = KaleidoscopeBountifulFares.MODID)
public final class KBFScarecrowTooltipHandler {

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (!(stack.getItem() instanceof BlockItem blockItem)) {
            return;
        }
        if (!blockItem.getBlock().defaultBlockState().is(KBFBlockTags.SCARECROWS)) {
            return;
        }
        event.getToolTip().add(Component.translatable("tooltip.kaleidoscope_bountiful_fares.scarecrow_farmland_protection")
                .withStyle(ChatFormatting.GRAY)
        );
    }
}
