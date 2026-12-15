package show.tatd.mod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import show.tatd.mod.init.ModBlock;
import show.tatd.mod.init.ModItem;
import show.tatd.mod.init.ModTab;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

public class TrailAndTalesDelightMod implements ModInitializer {
    public static final String MOD_ID = "trailandtales_delight";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModBlock.init();
        ModItem.init();
        ModTab.init();
        // Cho Bếp bùn và Nồi nấu bằng gốm dùng chung block entity của FD
        ModBlockEntityTypes.STOVE.get().addValidBlock(ModBlock.MUD_STOVE);
        ModBlockEntityTypes.COOKING_POT.get().addValidBlock(ModBlock.POTTERY_COOKING_POT);
    }
}
