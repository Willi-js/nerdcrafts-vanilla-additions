package willi.js.buildingutilities.datagen.recipes;

import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.Items;

import static willi.js.buildingutilities.SirWilliJsBuildingUtilities.id;

public class BeeNestRecipe extends AbstractBlockFamilyRecipes{
    public BeeNestRecipe(BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        super(recipes, advancements);
    }

    @Override
    public void buildRecipes() {
        shapeless(RecipeCategory.BUILDING_BLOCKS, Items.BEE_NEST)
                .requires(Items.WHEAT, 4)
                .requires(Items.HONEYCOMB, 4)
                .unlockedBy(getItemName(Items.HONEYCOMB), has(Items.HONEYCOMB))
                .save(output, id("bee_nest_from_honeycomb").getPath());
    }
}
