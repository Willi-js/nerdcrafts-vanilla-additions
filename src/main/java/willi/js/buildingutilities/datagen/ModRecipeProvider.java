package willi.js.buildingutilities.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.data.recipes.RecipeProvider;

import willi.js.buildingutilities.datagen.recipes.*;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                new AndesiteFamilyRecipes(recipes, advancements).buildRecipes();
                new DioriteFamilyRecipes(recipes, advancements).buildRecipes();
                new GraniteFamilyRecipes(recipes, advancements).buildRecipes();
                new TuffFamilyRecipes(recipes, advancements).buildRecipes();
                new BlackstoneFamilyRecipes(recipes, advancements).buildRecipes();
                new DeepslateFamilyRecipes(recipes, advancements).buildRecipes();
                new CoralCraftingRecipes(recipes, advancements).buildRecipes();
                new AmethystRecipes(recipes, advancements).buildRecipes();
                new BeeNestRecipe(recipes, advancements).buildRecipes();
                new CalciteFamilyRecipes(recipes, advancements).buildRecipes();
            }
        };
    }

    @Override
    public String getName() {
        return "Nerdcraft's Vanilla+ Additions";
    }
}
