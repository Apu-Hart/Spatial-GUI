package org.tastytrash.spatialGUI.compat;

//? if fabric {
import net.fabricmc.loader.api.FabricLoader;
//?} else if neoforge {
/*import net.neoforged.fml.loading.LoadingModList;
*///?} else {
/*import net.minecraftforge.fml.loading.LoadingModList;
*///?}

public final class ModLoaded {
    private ModLoaded() {}

    public static final boolean INVMOVE = check("invmove");
    public static final boolean MULTIPLAYER = check("spatial_gui_multiplayer");
    public static final boolean VULKANMOD = check("vulkanmod");
    public static final boolean RECIPE_VIEWER = check("emi") || check("jei") || check("roughlyenoughitems") || check("rrv") || check("eiv");

    public static boolean check(String id) {
        //? if fabric {
        return FabricLoader.getInstance().isModLoaded(id);
        //?} else {
        /*return LoadingModList.get().getModFileById(id) != null;
        *///?}
    }
}
