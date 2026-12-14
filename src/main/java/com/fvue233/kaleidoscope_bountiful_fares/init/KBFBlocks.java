package com.fvue233.kaleidoscope_bountiful_fares.init;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import com.github.ysbbbbbb.kaleidoscopecookery.block.decoration.CandiedSkewerBlock;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface KBFBlocks {
    DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(KaleidoscopeBountifulFares.MODID);

    /** 青金石莓串 */
    DeferredBlock<CandiedSkewerBlock> CANDIED_LAPISBERRIES_SKEWER_UPRIGHT = BLOCKS.register("candied_lapisberries_skewer_upright",
            () -> new CandiedSkewerBlock(12, KBFItems.CANDIED_LAPISBERRIES_SKEWER, 0, true));
    /** 裹糖青金石莓串 */
    DeferredBlock<CandiedSkewerBlock> CANDIED_LAPISBERRIES_SKEWER_SIDE = BLOCKS.register("candied_lapisberries_skewer_side",
            () -> new CandiedSkewerBlock(5, KBFItems.CANDIED_LAPISBERRIES_SKEWER, 0, false));

    static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
