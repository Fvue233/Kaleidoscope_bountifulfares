package com.fvue233.kaleidoscope_bountiful_fares.init;

import com.github.ysbbbbbb.kaleidoscopecookery.item.KitchenKnifeItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.item.Item;

public interface KBFItems {
   DeferredRegister.Items ITEMS = DeferredRegister.createItems("kaleidoscope_bountiful_fares");

   /** 陶瓷厨刀 */
   DeferredItem<Item> CERAMIC_KITCHEN_KNIFE = ITEMS.register("ceramic_kitchen_knife", () -> new KitchenKnifeItem(KBFTiers.CERAMIC));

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
