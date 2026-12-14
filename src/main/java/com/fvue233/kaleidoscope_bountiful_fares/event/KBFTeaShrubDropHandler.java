package com.fvue233.kaleidoscope_bountiful_fares.event;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import com.fvue233.kaleidoscope_bountiful_fares.config.KBFCommonConfig;
import net.hecco.bountifulfares.definition.block.custom.TeaShrubBlock;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = KaleidoscopeBountifulFares.MODID)
public final class KBFTeaShrubDropHandler {

    @SubscribeEvent
    public static void onHarvestTeaLeaves(PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (event.isCanceled() || !event.getItemStack().is(Items.SHEARS)) {
            return;
        }

        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof TeaShrubBlock)) {
            return;
        }
        if (state.getValue(TeaShrubBlock.AGE) < 3 || state.getValue(TeaShrubBlock.BERRIES)) {
            return;
        }

        if (level.random.nextDouble() < KBFCommonConfig.TEA_BERRIES_DROP_CHANCE.get()) {
            Block.popResource(level, pos, new ItemStack(BFItems.TEA_BERRIES.get()));
        }
    }

    @SubscribeEvent
    public static void onBreakTeaShrub(BlockEvent.BreakEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        Player player = event.getPlayer();
        if (player.isCreative()) {
            return;
        }

        BlockState state = event.getState();
        if (!(state.getBlock() instanceof TeaShrubBlock)) {
            return;
        }
        if (state.getValue(TeaShrubBlock.AGE) < 3 || state.getValue(TeaShrubBlock.BERRIES)) {
            return;
        }

        BlockPos pos = event.getPos();
        if (level.random.nextDouble() < KBFCommonConfig.TEA_BERRIES_DROP_CHANCE.get()) {
            Block.popResource(level, pos, new ItemStack(BFItems.TEA_BERRIES.get()));
        }
    }
}
