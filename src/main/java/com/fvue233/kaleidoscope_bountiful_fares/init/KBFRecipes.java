package com.fvue233.kaleidoscope_bountiful_fares.init;

import com.fvue233.kaleidoscope_bountiful_fares.KaleidoscopeBountifulFares;
import com.fvue233.kaleidoscope_bountiful_fares.recipe.CeramicKnifeDyeingRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class KBFRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, KaleidoscopeBountifulFares.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<?>> CERAMIC_KNIFE_DYEING = RECIPE_SERIALIZERS.register("ceramic_knife_dyeing",
            () -> new SimpleCraftingRecipeSerializer<>(CeramicKnifeDyeingRecipe::new));

    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register(eventBus);
    }
}
