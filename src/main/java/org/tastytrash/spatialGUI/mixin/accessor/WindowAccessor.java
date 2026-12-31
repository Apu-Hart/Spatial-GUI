package org.tastytrash.spatialGUI.mixin.accessor;

import com.mojang.blaze3d.platform.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Window.class)
public interface WindowAccessor {
    @Accessor("guiScale")
    //? if >1.21.1 {
    int spatialGUI$getRawGuiScale();
    //?} else {
    /*double spatialGUI$getRawGuiScale();
    *///?}
}
