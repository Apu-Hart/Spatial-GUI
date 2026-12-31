package org.tastytrash.spatialGUI.mixin.accessor;

import org.spongepowered.asm.mixin.Mixin;
//? if >1.21.1 {
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractRecipeBookScreen.class)
public interface RecipeBookScreenAccessor {
    @Accessor("recipeBookComponent")
    RecipeBookComponent<?> spatialGUI$getRecipeBook();
}
//?} else {
/*@Mixin(net.minecraft.client.gui.screens.Screen.class)
public interface RecipeBookScreenAccessor {}
*///?}
