package org.tastytrash.spatialGUI.mixin.compat;

import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
//? if >1.20.1 {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.tastytrash.spatialGUI.api.SpatialGUIAPI;
import org.tastytrash.spatialGUI.client.SpatialGUIClient;
//?}

@Mixin(Screen.class)
public class SmoothGuiMixin {
    //? if >1.20.1 {
    //? if >=26.1.2 {
    @WrapMethod(method = "extractTransparentBackground")
            //?} else {
    /*@WrapMethod(method = "renderTransparentBackground")
     *///?}
    private void spatialGUI$removeBackground(GuiGraphicsExtractor graphics, Operation<Void> original) {
        if (!SpatialGUIClient.isEnabled() || SpatialGUIAPI.getCurrentScreen() != (Object) this) original.call(graphics);
    }
    //?}
}