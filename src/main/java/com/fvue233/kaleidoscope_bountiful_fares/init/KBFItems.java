package com.fvue233.kaleidoscope_bountiful_fares.init;

import com.chenjdy.kaleidoscope_orchards.init.ModFoods;
import com.fvue233.kaleidoscope_bountiful_fares.block.KbfKitchenKnifeItem;
import com.github.ysbbbbbb.kaleidoscopecookery.item.CandiedSkewerItem;
import com.github.ysbbbbbb.kaleidoscopecookery.item.FruitSkewerItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface KBFItems {
   DeferredRegister.Items ITEMS = DeferredRegister.createItems("kaleidoscope_bountiful_fares");

   /** 陶瓷厨刀 */
   DeferredItem<Item> CERAMIC_KITCHEN_KNIFE = ITEMS.register("ceramic_kitchen_knife", () -> new KbfKitchenKnifeItem(KBFTiers.CERAMIC));

    /** 青金石莓串 */
   DeferredItem<Item> LAPISBERRIES_SKEWER = ITEMS.register("lapisberries_skewer",
           () -> new FruitSkewerItem(new FoodProperties.Builder().nutrition(4).saturationModifier(0.1F).alwaysEdible().build()));
    /** 裹糖青金石莓串 */
   DeferredItem<Item> CANDIED_LAPISBERRIES_SKEWER = ITEMS.register("candied_lapisberries_skewer",
           () -> new CandiedSkewerItem(KBFBlocks.CANDIED_LAPISBERRIES_SKEWER_UPRIGHT::get, KBFBlocks.CANDIED_LAPISBERRIES_SKEWER_SIDE::get,
                   new FoodProperties.Builder().nutrition(16).saturationModifier(0.3F).alwaysEdible().build()));



   /** 李子果切 **/
   DeferredItem<Item> PLUM_SLICES = ITEMS.register("plum_slices",
            () -> new Item((new Item.Properties()).food(ModFoods.FRUIT_SLICES)));
   /** 朽老苹果果切  **/
    DeferredItem<Item> HOARY_APPLE_SLICES = ITEMS.register("hoary_apple_slices",
            () -> new Item((new Item.Properties()).food(ModFoods.FRUIT_SLICES)));
    /** 百香果 **/
    DeferredItem<Item> PASSION_SLICES = ITEMS.register("passion_slices",
            () -> new Item((new Item.Properties()).food(ModFoods.FRUIT_SLICES)));


    /** 绿茶茶包 */
   DeferredItem<Item> GREEN_TEA_BAG = ITEMS.register("green_tea_bag", () -> new Item(new Item.Properties()));
    /** 红茶茶包 */
   DeferredItem<Item> BLACK_TEA_BAG = ITEMS.register("black_tea_bag", () -> new Item(new Item.Properties()));
    /** 洋甘菊茶包 */
   DeferredItem<Item> CHAMOMILE_TEA_BAG = ITEMS.register("chamomile_tea_bag", () -> new Item(new Item.Properties()));
    /** 金银花茶包 */
   DeferredItem<Item> HONEYSUCKLE_TEA_BAG = ITEMS.register("honeysuckle_tea_bag", () -> new Item(new Item.Properties()));
    /** 风铃草花茶包 */
   DeferredItem<Item> BELLFLOWER_TEA_BAG = ITEMS.register("bellflower_tea_bag", () -> new Item(new Item.Properties()));
    /** 火炬花茶包 */
   DeferredItem<Item> TORCHFLOWER_TEA_BAG = ITEMS.register("torchflower_tea_bag", () -> new Item(new Item.Properties()));
    /** 槲寄生茶包 */
   DeferredItem<Item> MISTLETOE_TEA_BAG = ITEMS.register("mistletoe_tea_bag", () -> new Item(new Item.Properties()));

    static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
