package org.tastytrash.spatialGUI.compat;

import org.tastytrash.spatialGUI.render.SpatialGUIRenderer;

public final class InvMoveCompat {
    public static boolean playerRotates() {
        return (ModLoaded.INVMOVE || ModLoaded.MULTIPLAYER) && SpatialGUIRenderer.isCrosshairModeActive();
    }
}
