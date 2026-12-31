package org.tastytrash.spatialGUI.mixin.hud;

import org.spongepowered.asm.mixin.Mixin;

//? if forge {
/*import net.minecraftforge.client.gui.overlay.ForgeGui;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.tastytrash.spatialGUI.api.SpatialGUIAPI;
import org.tastytrash.spatialGUI.client.SpatialGUIClient;

@Mixin(value = ForgeGui.class, remap = false)
public class ForgeGuiMixin {
    @Inject(method = "renderTitle", at = @At("HEAD"), cancellable = true)
    private void spatialGUI$hideTitle(CallbackInfo ci) {
        if (SpatialGUIAPI.isActive()) ci.cancel();
    }

    @Inject(method = "renderChat", at = @At("HEAD"), cancellable = true)
    private void spatialGUI$hideChat(CallbackInfo ci) {
        if (SpatialGUIClient.shouldHideChat()) ci.cancel();
    }
}
*///?} else {
@Mixin(net.minecraft.client.Minecraft.class)
public class ForgeGuiMixin {}
//?}
