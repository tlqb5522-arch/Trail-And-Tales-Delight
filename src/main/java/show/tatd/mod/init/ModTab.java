package show.tatd.mod.init;

import java.util.List;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import show.tatd.mod.TrailAndTalesDelightMod;

public class ModTab {
    public static final ResourceKey<CreativeModeTab> TABS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, TrailAndTalesDelightMod.id("item"));

    private static final List<Item> ITEMS = List.of(
            ModItem.MUD_STOVE,
            ModItem.POTTERY_COOKING_POT,
            ModItem.LANTERN_FRUIT_CRATE,
            ModItem.PITCHER_TARO_CRATE,
            ModItem.POTTERY_BOWL,
            ModItem.CHERRY_IRON_KNIFE,
            ModItem.SNIFFER_EGGSHELL_KNIFE,
            ModItem.BAKED_TORCHFLOWER_SEEDS,
            ModItem.CHERRY_PETAL,
            ModItem.DRIED_CHERRY_PETAL,
            ModItem.BAKED_PITCHER_POD,
            ModItem.PITCHER_PLANT,
            ModItem.TARO,
            ModItem.COOKED_TARO,
            ModItem.LANTERN_FRUIT,
            ModItem.GOLDEN_LANTERN_FRUIT,
            ModItem.LANTERN_FRUIT_SEEDS,
            ModItem.FRIED_SNIFFER_EGG,
            ModItem.ANCIENT_COFFEE,
            ModItem.TORCHFLOWER_TEA,
            ModItem.CHERRY_PETAL_TEA,
            ModItem.PITCHER_PLANT_TEA,
            ModItem.CURD_BLOCK,
            ModItem.CHERRY_CAKE,
            ModItem.CHERRY_CHEESE_PIE,
            ModItem.CHEESE_WHEEL,
            ModItem.CHERRY_CAKE_SLICE,
            ModItem.CHERRY_CHEESE_PIE_SLICE,
            ModItem.CHEESE_SLICE,
            ModItem.CHERRY_CHEESE_SLICE,
            ModItem.SNIFFER_EGGSHELL,
            ModItem.COOKED_SNIFFER_EGG_BLOCK,
            ModItem.STUFFED_SNIFFER_EGG_BLOCK,
            ModItem.STUFFED_SNIFFER_EGG);

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TABS, FabricCreativeModeTab.builder()
                .title(Component.translatable("ItemGroup.trailandtales_delight.item"))
                .icon(() -> new ItemStack(ModItem.MUD_STOVE))
                .displayItems((parameters, output) -> ITEMS.forEach(output::accept))
                .build());
    }
}
