package com.fvue233.kaleidoscope_bountiful_fares.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class KBFCommonConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.DoubleValue TEA_BERRIES_DROP_CHANCE;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        builder.comment("通用配置").push("Common Config");
        TEA_BERRIES_DROP_CHANCE = builder
                .comment("用剪刀从成熟茶树采收茶叶，或破坏（砍掉）成熟茶树时，额外掉落一颗茶果的概率.")
                .comment("Probability (0.0 - 1.0) that harvesting tea leaves from a mature tea shrub with shears, or breaking a mature tea shrub, also drops a tea berry.")
                .defineInRange("teaBerriesDropChance", 0.08D, 0.0D, 1.0D);
        builder.pop();

        SPEC = builder.build();
    }
}
