package com.fvue233.kaleidoscope_bountiful_fares.init;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import com.fvue233.kaleidoscope_bountiful_fares.block.KbfTeacupBlock;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public final class KBFTeacups {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(KaleidoscopeBountifulFares.MODID);

    private static final List<Cup> CUPS = new ArrayList<>();

    public static final DeferredBlock<KbfTeacupBlock> WATER_CUP = register("water_cup", BFItems.WATER_CUP);
    public static final DeferredBlock<KbfTeacupBlock> GREEN_TEA = register("green_tea", BFItems.GREEN_TEA_CUP);
    public static final DeferredBlock<KbfTeacupBlock> BLACK_TEA = register("black_tea", BFItems.BLACK_TEA_CUP);
    public static final DeferredBlock<KbfTeacupBlock> CHAMOMILE_TEA = register("chamomile_tea", BFItems.CHAMOMILE_TEA_CUP);
    public static final DeferredBlock<KbfTeacupBlock> HONEYSUCKLE_TEA = register("honeysuckle_tea", BFItems.HONEYSUCKLE_TEA_CUP);
    public static final DeferredBlock<KbfTeacupBlock> BELLFLOWER_TEA = register("bellflower_tea", BFItems.BELLFLOWER_TEA_CUP);
    public static final DeferredBlock<KbfTeacupBlock> TORCHFLOWER_TEA = register("torchflower_tea", BFItems.TORCHFLOWER_TEA_CUP);
    public static final DeferredBlock<KbfTeacupBlock> MISTLETOE_TEA = register("mistletoe_tea", BFItems.MISTLETOE_TEA_CUP);

    private static DeferredBlock<KbfTeacupBlock> register(String name, Supplier<Item> cupItem) {
        DeferredBlock<KbfTeacupBlock> block = BLOCKS.register(name, () -> new KbfTeacupBlock(4, cupItem));
        CUPS.add(new Cup(block, cupItem));
        return block;
    }

    @Nullable
    public static Block blockFor(Item item) {
        for (Cup cup : CUPS) {
            if (cup.item().get() == item) {
                return cup.block().get();
            }
        }
        return null;
    }

    public static boolean isCupItem(Item item) {
        return blockFor(item) != null;
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }

    public record Cup(DeferredBlock<KbfTeacupBlock> block, Supplier<Item> item) {
    }
}
