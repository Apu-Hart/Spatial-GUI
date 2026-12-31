package org.tastytrash.spatialGUI.mixin.accessor;

import org.spongepowered.asm.mixin.Mixin;

//? if >1.21.1 {
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GameRenderer.class)
public interface GameRendererAccessor {
    @Accessor("guiRenderer")
    GuiRenderer spatialGUI$getGuiRenderer();

    @Accessor("fogRenderer")
    FogRenderer spatialGUI$getFogRenderer();
}
//?} else {
/*@Mixin(net.minecraft.client.renderer.GameRenderer.class)
public interface GameRendererAccessor {}
*///?}