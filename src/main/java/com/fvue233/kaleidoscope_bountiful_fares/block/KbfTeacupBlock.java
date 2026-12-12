package com.fvue233.kaleidoscope_bountiful_fares.block;

import com.github.ysbbbbbb.kaleidoscopecookery.block.drink.TeacupBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.function.Supplier;

public class KbfTeacupBlock extends TeacupBlock {
    private final Supplier<Item> cupItem;

    public KbfTeacupBlock(int maxCount, Supplier<Item> cupItem) {
        super(maxCount, null);
        this.cupItem = cupItem;
    }

    public Supplier<Item> getCupItem() {
        return this.cupItem;
    }

    @Override
    public Item asItem() {
        return this.cupItem.get();
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                           Player player, InteractionHand hand, BlockHitResult hit) {
        if (hand == InteractionHand.MAIN_HAND && stack.is(this.cupItem.get())) {
            int cupCount = state.getValue(this.getCupCountProperty());
            if (cupCount >= this.getMaxCount()) {
                return ItemInteractionResult.CONSUME;
            }
            int teaCount = state.getValue(this.getTeaCountProperty());
            level.setBlockAndUpdate(pos, state
                    .setValue(this.getCupCountProperty(), cupCount + 1)
                    .setValue(this.getTeaCountProperty(), teaCount + 1));
            level.playSound(player, pos, this.soundType.getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);
            stack.shrink(1);
            return ItemInteractionResult.SUCCESS;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }
}
