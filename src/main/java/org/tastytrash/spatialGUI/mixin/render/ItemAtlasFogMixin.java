package org.tastytrash.spatialGUI.mixin.render;

import org.spongepowered.asm.mixin.Mixin;

//? if >1.21.1 {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.tastytrash.spatialGUI.mixin.accessor.GameRendererAccessor;
//?}
//? if >=26.1.2 {
import net.minecraft.client.gui.render.GuiItemAtlas;
import net.minecraft.client.renderer.item.ItemStackRenderState;
//?} else if >1.21.1 {
/*import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
*///?}

//? if >=26.1.2 {
@Mixin(GuiItemAtlas.class)
public class ItemAtlasFogMixin {
    @WrapMethod(method = "drawToSlot")
    private void spatialGUI$drawWithoutFog(int x, int y, boolean clear, ItemStackRenderState item, Operation<Void> original) {
        var fog = RenderSystem.getShaderFog();
        RenderSystem.setShaderFog(((GameRendererAccessor) Minecraft.getInstance().gameRenderer).spatialGUI$getFogRenderer().getBuffer(FogRenderer.FogMode.NONE));
        original.call(x, y, clear, item);
        RenderSystem.setShaderFog(fog);
    }
}
//?} else if >1.21.1 {
/*@Mixin(GuiRenderer.class)
public class ItemAtlasFogMixin {
    @WrapMethod(method = "renderItemToAtlas")
    private void spatialGUI$drawWithoutFog(TrackingItemStackRenderState item, PoseStack poseStack, int x, int y, int size, Operation<Void> original) {
        var fog = RenderSystem.getShaderFog();
        RenderSystem.setShaderFog(((GameRendererAccessor) Minecraft.getInstance().gameRenderer).spatialGUI$getFogRenderer().getBuffer(FogRenderer.FogMode.NONE));
        original.call(item, poseStack, x, y, size);
        RenderSystem.setShaderFog(fog);
    }
}
*///?} else {
/*@Mixin(net.minecraft.client.Minecraft.class)
public class ItemAtlasFogMixin {}
*///?}
