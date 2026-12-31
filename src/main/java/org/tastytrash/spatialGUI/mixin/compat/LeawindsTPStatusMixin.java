package org.tastytrash.spatialGUI.mixin.compat;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.tastytrash.spatialGUI.api.SpatialGUIAPI;
import org.tastytrash.spatialGUI.client.SpatialGUIClient;

@Pseudo
@Mixin(targets = "com.github.leawind.thirdperson.ThirdPersonStatus", remap = false)
public class LeawindsTPStatusMixin {
    @ModifyReturnValue(method = "isRenderingInThirdPerson", at = @At("RETURN"), require = 0)
    private static boolean spatialGUI$ignoreForcedThirdPerson(boolean original) {
        return original && !spatialGUI$isThirdPersonForced();
    }

    @ModifyReturnValue(method = "useCameraEntityOpacity", at = @At("RETURN"), require = 0)
    private static boolean spatialGUI$disableFade(boolean original) {
        return original && !SpatialGUIAPI.isActive();
    }

    @ModifyReturnValue(method = "shouldRenderThirdPersonCrosshair", at = @At("RETURN"), require = 0)
    private static boolean spatialGUI$hideCrosshairInThirdPerson(boolean original) {
        return original && !SpatialGUIAPI.isThirdPersonMode();
    }

    @Unique
    private static boolean spatialGUI$isThirdPersonForced() {
        var renderer = SpatialGUIClient.renderer();
        if (renderer == null) return false;
        if (renderer.shouldCapture()) return !SpatialGUIClient.getWasThirdPersonCamera();
        return renderer.isClosingThirdToFirstPerson() && !renderer.isCameraClosingFinished();
    }
}
