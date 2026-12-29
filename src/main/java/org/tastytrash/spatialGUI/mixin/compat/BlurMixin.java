package org.tastytrash.spatialGUI.mixin.compat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.tastytrash.spatialGUI.client.SpatialGUIClient;
import org.tastytrash.spatialGUI.render.SpatialGUIRenderer;

//? if !forge {
@Mixin(targets = "eu.midnightdust.blur.Blur", remap = false)
//?} else {
/*@Mixin(Minecraft.class)
 *///?}
public class BlurMixin {
    @Inject(method = {"renderBackground", "renderRotatedGradient"}, at = @At("HEAD"), cancellable = true, remap = false, require = 0)
    private static void spatialGUI$disableBlur(CallbackInfo ci) {
        Screen screen = SpatialGUIRenderer.currentScreen();
        if (SpatialGUIClient.isEnabled() && (screen == null || SpatialGUIClient.shouldHookScreen(screen))) ci.cancel();
    }
}