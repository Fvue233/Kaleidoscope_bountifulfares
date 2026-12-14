package com.fvue233.kaleidoscope_bountiful_fares.recipe;

import com.fvue233.kaleidoscope_bountiful_fares.init.KBFItems;
import com.fvue233.kaleidoscope_bountiful_fares.init.KBFRecipes;
import com.google.common.collect.Lists;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.List;

public class CeramicKnifeDyeingRecipe extends CustomRecipe {
    public CeramicKnifeDyeingRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        boolean difference = false;
        Item dyeItem = null;
        int dyeCount = 0;
        ItemStack knifeStack = ItemStack.EMPTY;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            Item item = stack.getItem();
            if (item instanceof DyeItem) {
                dyeCount++;
                if (dyeItem == null) {
                    dyeItem = item;
                } else if (dyeItem != item) {
                    difference = true;
                }
            } else if (item == KBFItems.CERAMIC_KITCHEN_KNIFE.get()) {
                if (knifeStack.isEmpty()) {
                    knifeStack = stack;
                } else if (knifeStack.is(item)
                        && DyedItemColor.getOrDefault(knifeStack, -1) == DyedItemColor.getOrDefault(stack, -1)) {
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        if (knifeStack.isEmpty()) {
            return false;
        }
        return difference || dyeCount == 1;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider provider) {
        List<DyeItem> dyes = Lists.newArrayList();
        ItemStack knifeStack = ItemStack.EMPTY;
        int knifeCount = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            Item item = stack.getItem();
            if (item instanceof DyeItem dyeItem) {
                dyes.add(dyeItem);
            }
            if (item == KBFItems.CERAMIC_KITCHEN_KNIFE.get()) {
                knifeCount++;
                if (knifeStack.isEmpty()) {
                    knifeStack = stack;
                }
            }
        }
        if (dyes.isEmpty() || knifeStack.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack result = DyedItemColor.applyDyes(knifeStack, dyes);
        result.setCount(knifeCount);
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return KBFRecipes.CERAMIC_KNIFE_DYEING.get();
    }
}
