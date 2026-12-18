package com.fvue233.kaleidoscope_bountiful_fares.init;

import com.github.ysbbbbbb.kaleidoscopecookery.init.registry.PlateRegistry;
import net.hecco.bountifulfares.registry.content.BFItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Objects;

public class KBFCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "kaleidoscope_bountiful_fares");

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> KALEIDOSCOPE_BOUNTIFUL_FOODS =
            CREATIVE_MODE_TABS.register("kaleidoscope_bountiful_foods", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.kaleidoscope_bountiful_fares"))
                    .icon(() -> new ItemStack(Objects.requireNonNull(BuiltInRegistries.ITEM.get(
                            ResourceLocation.fromNamespaceAndPath("bountifulfares", "green_tea_cup")))))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(BFItems.WATER_CUP.get());
                        output.accept(BFItems.GREEN_TEA_CUP.get());
                        output.accept(BFItems.BLACK_TEA_CUP.get());
                        output.accept(BFItems.CHAMOMILE_TEA_CUP.get());
                        output.accept(BFItems.HONEYSUCKLE_TEA_CUP.get());
                        output.accept(BFItems.BELLFLOWER_TEA_CUP.get());
                        output.accept(BFItems.TORCHFLOWER_TEA_CUP.get());
                        output.accept(BFItems.MISTLETOE_TEA_CUP.get());

                        output.accept(KBFItems.GREEN_TEA_BAG.get());
                        output.accept(KBFItems.BLACK_TEA_BAG.get());
                        output.accept(KBFItems.CHAMOMILE_TEA_BAG.get());
                        output.accept(KBFItems.HONEYSUCKLE_TEA_BAG.get());
                        output.accept(KBFItems.BELLFLOWER_TEA_BAG.get());
                        output.accept(KBFItems.TORCHFLOWER_TEA_BAG.get());
                        output.accept(KBFItems.MISTLETOE_TEA_BAG.get());

                        output.accept(PlateRegistry.getItem(KBFPlate.HOARY_APPLE_PLATTER));
                        output.accept(PlateRegistry.getItem(KBFPlate.ORANGE_PLATTER));
                        output.accept(PlateRegistry.getItem(KBFPlate.PLUM_PLATTER));
                        output.accept(PlateRegistry.getItem(KBFPlate.LEMON_PLATTER));
                        output.accept(PlateRegistry.getItem(KBFPlate.SPONGEKIN_PLATTER));
                        output.accept(PlateRegistry.getItem(KBFPlate.PASSION_PLATTER));

                        if (!ModList.get().isLoaded("kaleidoscope_chinesefood")) {
                            output.accept(PlateRegistry.getItem(KBFPlate.GOLDEN_APPLE_PLATTER));
                        }
                        if (ModList.get().isLoaded("nomansland")) {
                            output.accept(PlateRegistry.getItem(KBFPlate.PEAR_PLATTER));
                        }

                        if (ModList.get().isLoaded("kaleidoscope_orchards")) {
                            output.accept(KBFItems.PASSION_SLICES);
                            output.accept(KBFItems.PLUM_SLICES);
                            output.accept(KBFItems.HOARY_APPLE_SLICES);
                        }

                        output.accept(KBFItems.CERAMIC_KITCHEN_KNIFE.get());
                        output.accept(KBFItems.LAPISBERRIES_SKEWER.get());
                        output.accept(KBFItems.CANDIED_LAPISBERRIES_SKEWER.get());
                    })
                    .build());

    private static void addItemIfExists(CreativeModeTab.Output output, String namespace, String path) {
        Item item = BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(namespace, path));
        output.accept(Objects.requireNonNull(item));
    }

    public static void register(net.neoforged.bus.api.IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
