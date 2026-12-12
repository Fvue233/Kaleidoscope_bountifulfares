package com.fvue233.kaleidoscope_bountiful_fares.event;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFTeacups;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = KaleidoscopeBountifulFares.MODID)
public final class KBFTeacupPlacementHandler {

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) {
            return;
        }
        Player player = event.getEntity();
        if (!player.isSecondaryUseActive()) {
            return;
        }
        ItemStack stack = event.getItemStack();
        if (stack.isEmpty()) {
            return;
        }
        Block block = KBFTeacups.blockFor(stack.getItem());
        if (block == null) {
            return;
        }

        Level level = event.getLevel();
        BlockPos clickedPos = event.getPos();
        Direction face = event.getFace();
        if (face == null) {
            return;
        }
        BlockState clickedState = level.getBlockState(clickedPos);

        BlockPos targetPos;
        if (clickedState.canBeReplaced()) {
            targetPos = clickedPos;
        } else if (face == Direction.UP) {
            targetPos = clickedPos.above();
            if (!level.getBlockState(targetPos).canBeReplaced()) {
                return;
            }
        } else {
            return;
        }

        BlockHitResult targetHit = new BlockHitResult(event.getHitVec().getLocation(), face, targetPos,
                event.getHitVec().isInside());
        BlockPlaceContext context = new BlockPlaceContext(player, event.getHand(), stack, targetHit);
        BlockState placementState = block.getStateForPlacement(context);
        if (placementState == null || !placementState.canSurvive(level, targetPos)) {
            return;
        }
        if (!player.mayUseItemAt(targetPos, face, stack)) {
            return;
        }

        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);

        level.setBlock(targetPos, placementState, 11);
        SoundType soundType = block.getSoundType(placementState, level, targetPos, player);
        level.playSound(player, targetPos, soundType.getPlaceSound(), SoundSource.BLOCKS,
                (soundType.getVolume() + 1.0F) / 2.0F, soundType.getPitch() * 0.8F);
        level.gameEvent(GameEvent.BLOCK_PLACE, targetPos, GameEvent.Context.of(player, placementState));
        placementState.getBlock().setPlacedBy(level, targetPos, placementState, player, stack);

        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
        if (player instanceof ServerPlayer serverPlayer) {
            CriteriaTriggers.PLACED_BLOCK.trigger(serverPlayer, targetPos, stack);
        }
    }
}
