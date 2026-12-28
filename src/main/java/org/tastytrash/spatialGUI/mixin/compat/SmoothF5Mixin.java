package org.tastytrash.spatialGUI.mixin.compat;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.tastytrash.spatialGUI.client.SpatialGUIClient;

//? if >=26.1.2 && <26.2 || >=26.3 {
@Pseudo
@Mixin(targets = "net.countered.smoothf5.camera.CameraState", remap = false)
//?} else if >1.20.1 && <=1.21.1 {
/*@Pseudo
@Mixin(targets = "net.countered.smoothf5.logic.CameraSmoother", remap = false)
*///?} else {
/*@Mixin(value = Camera.class, priority = 1500)
 *///?}
public class SmoothF5Mixin {
    //? if >=26.1.2 && <26.2 || >=26.3 {
    @Shadow(remap = false) public boolean initialized;
    @Shadow(remap = false) public boolean isTransitioning;

    @Inject(method = "consumeDeltaSeconds", at = @At("HEAD"), remap = false)
    private void spatialGUI$snap(CallbackInfoReturnable<Float> cir) {
        if (!spatialGUI$active()) return;
        initialized = false;
        isTransitioning = false;
    }
    //?} else if >1.20.1 && <=1.21.1 {
    /*@Inject(method = "onSetupTail", at = @At("HEAD"), remap = false)
    private void spatialGUI$snap(CallbackInfo ci, @Local(argsOnly = true) boolean detached) {
        if (!spatialGUI$active()) return;
        try {
            var field = getClass().getDeclaredField("state");
            field.setAccessible(true);
            var state = field.get(this);
            state.getClass().getField("isTransitioning").set(state, false);
            state.getClass().getField("shouldSnapNextTail").set(state, detached);
        } catch (Exception ignored) {}
    }
    *///?} else {
    /*@Shadow(remap = false) private boolean smooth_f5$isTransitioning;
    @Shadow(remap = false) private boolean smooth_f5$shouldSnapNextTail;

    @Inject(method = {"update", "setup"}, at = @At("HEAD"))
    private void spatialGUI$snap(CallbackInfo ci) {
        if (!spatialGUI$active()) return;
        smooth_f5$isTransitioning = false;
        smooth_f5$shouldSnapNextTail = ((Camera) (Object) this).isDetached();
    }
    *///?}

    @Unique
    private static boolean spatialGUI$active() {
        var renderer = SpatialGUIClient.renderer();
        return renderer != null && SpatialGUIClient.isEnabled() && (renderer.shouldCapture() || renderer.isClosingWithCameraTransition());
    }
}