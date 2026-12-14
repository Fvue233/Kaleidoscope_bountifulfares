package com.fvue233.kaleidoscope_bountiful_fares.init;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class KBFBlockTags {

    public static final TagKey<Block> SCARECROWS = TagKey.create(
            Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(KaleidoscopeBountifulFares.MODID, "scarecrows")
    );
}
