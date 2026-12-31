package org.tastytrash.spatialGUI.mixin.screen;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.tastytrash.spatialGUI.mixin.accessor.ScreenInvoker;
import org.tastytrash.spatialGUI.render.WorldScreenRenderer;
//? if >1.21.1 {
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
//?} else {
/*import net.minecraft.client.gui.screens.inventory.AbstractFurnaceScreen;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
*///?}

//? if >1.21.1 {
@Mixin(AbstractRecipeBookScreen.class)
//?} else {
/*@Mixin({InventoryScreen.class, CraftingScreen.class, AbstractFurnaceScreen.class})
*///?}
public class AbstractRecipeBookScreenMixin {
    @Inject(method = "mouseClicked", at = @At("TAIL"))
    private void spatialGUI$clearHiddenBookFocus(CallbackInfoReturnable<Boolean> cir) {
        var screen = (AbstractContainerScreen<?>) (Object) this;
        var book = WorldScreenRenderer.recipeBook(screen);
        if (book == null || book.isVisible() || screen.getFocused() != (Object) book) return;
        ((ScreenInvoker) screen).invokeClearFocus();
        var focused = screen.getFocused();
        if (focused != null) {
            focused.setFocused(false);
            screen.setFocused(null);
        }
    }
}
