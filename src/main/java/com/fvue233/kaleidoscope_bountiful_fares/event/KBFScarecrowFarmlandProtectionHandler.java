package com.fvue233.kaleidoscope_bountiful_fares.event;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = KaleidoscopeBountifulFares.MODID)
public final class KBFScarecrowFarmlandProtectionHandler {

    private static final int RANGE = 16;

    @SubscribeEvent
    public static void onFarmlandTrample(BlockEvent.FarmlandTrampleEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }

        BlockPos origin = event.getPos();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

        for (int x = -RANGE; x <= RANGE; x++) {
            for (int y = -RANGE; y <= RANGE; y++) {
                for (int z = -RANGE; z <= RANGE; z++) {
                    cursor.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);
                    if (level.getBlockState(cursor).is(KBFBlockTags.SCARECROWS)) {
                        event.setCanceled(true);
                        return;
                    }
                }
            }
        }
    }
}
