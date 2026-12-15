package show.tatd.mod.init;

import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import show.tatd.mod.TATDFoodValues;
import show.tatd.mod.TrailAndTalesDelightMod;
import show.tatd.mod.item.CherryIronKnife;
import show.tatd.mod.item.PitcherPlant;
import show.tatd.mod.item.SnifferEggshellKnife;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.CookingPotItem;
import vectorwing.farmersdelight.common.registry.ModItems;

import static vectorwing.farmersdelight.common.registry.ModItems.basicItem;

public class ModItem {
    //Feast Food
    public static final Item COOKED_SNIFFER_EGG_BLOCK = registerBlock("cooked_sniffer_egg_block", ModBlock.COOKED_SNIFFER_EGG_BLOCK, BlockItem::new, basicItem().stacksTo(1));

    public static final Item STUFFED_SNIFFER_EGG_BLOCK = registerBlock("stuffed_sniffer_egg_block", ModBlock.STUFFED_SNIFFER_EGG_BLOCK, BlockItem::new, basicItem().stacksTo(1));

    //Feast Portions
    public static final Item STUFFED_SNIFFER_EGG = register("stuffed_sniffer_egg",
            properties -> new ConsumableItem(properties, true),
            ModItems.bowlFoodItem(TATDFoodValues.STUFFED_SNIFFER_EGG, TATDFoodValues.STUFFED_SNIFFER_EGG_EFFECTS));

    //Cake&Pie
    public static final Item CHERRY_CHEESE_PIE = registerBlock("cherry_cheese_pie", ModBlock.CHERRY_CHEESE_PIE, BlockItem::new, basicItem());

    public static final Item CHERRY_CAKE = registerBlock("cherry_cake", ModBlock.CHERRY_CAKE, BlockItem::new, basicItem().stacksTo(1));

    public static final Item CHEESE_WHEEL = registerBlock("cheese_wheel", ModBlock.CHEESE_WHEEL, BlockItem::new, basicItem());

    //Cake&Pie Slice
    public static final Item CHERRY_CHEESE_PIE_SLICE = register("cherry_cheese_pie_slice",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.CHEESE_PIE_SLICE, TATDFoodValues.CHEESE_PIE_SLICE_EFFECTS));

    public static final Item CHERRY_CAKE_SLICE = register("cherry_cake_slice",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.CHERRY_CAKE_SLICE, TATDFoodValues.CHERRY_CAKE_SLICE_EFFECTS));

    public static final Item CHEESE_SLICE = register("cheese_slice",
            properties -> new ConsumableItem(properties, false),
            ModItems.foodItem(TATDFoodValues.CHEESE_SLICE));

    public static final Item CHERRY_CHEESE_SLICE = register("cherry_cheese_slice",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.CHERRY_CHEESE_SLICE, TATDFoodValues.CHERRY_CHEESE_SLICE_EFFECTS));

    //Crop (hạt giống mang tên vật phẩm riêng, không dùng tên khối)
    public static final Item LANTERN_FRUIT_SEEDS = registerItemNameBlock("lantern_fruit_seeds", ModBlock.BUDDING_LANTERN_FRUIT_CROP, BlockItem::new, basicItem());

    //Tool
    public static final Item POTTERY_COOKING_POT = registerBlock("pottery_cooking_pot", ModBlock.POTTERY_COOKING_POT, CookingPotItem::new, basicItem().stacksTo(1));

    public static final Item MUD_STOVE = registerBlock("mud_stove", ModBlock.MUD_STOVE, BlockItem::new, basicItem());

    //Crate
    public static final Item LANTERN_FRUIT_CRATE = registerBlock("lantern_fruit_crate", ModBlock.LANTERN_FRUIT_CRATE, BlockItem::new, basicItem());

    public static final Item PITCHER_TARO_CRATE = registerBlock("pitcher_taro_crate", ModBlock.PITCHER_TARO_CRATE, BlockItem::new, basicItem());

    //Knives
    public static final Item CHERRY_IRON_KNIFE = register("cherry_iron_knife", CherryIronKnife::new, CherryIronKnife.properties());

    public static final Item SNIFFER_EGGSHELL_KNIFE = register("sniffer_eggshell_knife", SnifferEggshellKnife::new, SnifferEggshellKnife.properties());

    //Basic Block
    public static final Item SNIFFER_EGGSHELL = registerBlock("sniffer_eggshell", ModBlock.SNIFFER_EGGSHELL, BlockItem::new, basicItem());

    // 26.3: Block không còn appendHoverText, chú thích chuyển sang BlockItem
    public static final Item CURD_BLOCK = registerBlock("curd_block", ModBlock.CURD_BLOCK,
            (block, properties) -> new BlockItem(block, properties) {
                @Override
                public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
                    super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
                    tooltipAdder.accept(Component.translatable(block.getDescriptionId() + ".tooltip").withStyle(ChatFormatting.GRAY));
                }
            }, basicItem());

    //Basic Food
    public static final Item FRIED_SNIFFER_EGG = register("fried_sniffer_egg",
            properties -> new ConsumableItem(properties, false),
            ModItems.foodItem(TATDFoodValues.FRIED_SNIFFER_EGG));

    public static final Item BAKED_PITCHER_POD = register("baked_pitcher_pod",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.PITCHER_POD, TATDFoodValues.PITCHER_POD_EFFECTS));

    public static final Item BAKED_TORCHFLOWER_SEEDS = register("baked_torchflower_seeds",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.TORCHFLOWER_SEEDS, TATDFoodValues.TORCHFLOWER_SEEDS_EFFECTS));

    public static final Item TARO = register("pitcher_taro",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.TARO, TATDFoodValues.TARO_EFFECTS));

    public static final Item COOKED_TARO = register("cooked_pitcher_taro",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.COOKED_TARO, TATDFoodValues.COOKED_TARO_EFFECTS));

    //Drink
    public static final Item ANCIENT_COFFEE = register("ancient_coffee",
            properties -> new ConsumableItem(properties, true, false),
            ModItems.drinkItem().food(TATDFoodValues.DRINK, TATDFoodValues.ANCIENT_COFFEE).rarity(Rarity.UNCOMMON));
    public static final Item PITCHER_PLANT_TEA = register("pitcher_plant_tea",
            properties -> new ConsumableItem(properties, true, false),
            ModItems.drinkItem().food(TATDFoodValues.DRINK, TATDFoodValues.PITCHER_PLANT_TEA));
    public static final Item TORCHFLOWER_TEA = register("torchflower_tea",
            properties -> new ConsumableItem(properties, true, false),
            ModItems.drinkItem().food(TATDFoodValues.DRINK, TATDFoodValues.TORCHFLOWER_TEA));
    public static final Item CHERRY_PETAL_TEA = register("cherry_petal_tea",
            properties -> new ConsumableItem(properties, true, false),
            ModItems.drinkItem().food(TATDFoodValues.DRINK, TATDFoodValues.CHERRY_PETAL_TEA));

    //Fruit
    public static final Item LANTERN_FRUIT = register("lantern_fruit",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.LANTERN_FRUIT, TATDFoodValues.LANTERN_FRUIT_EFFECTS));

    public static final Item GOLDEN_LANTERN_FRUIT = register("golden_lantern_fruit",
            properties -> new ConsumableItem(properties, true),
            ModItems.foodItem(TATDFoodValues.GOLDEN_LANTERN_FRUIT, TATDFoodValues.GOLDEN_LANTERN_FRUIT_EFFECTS).rarity(Rarity.RARE));

    //Basic Item
    public static final Item POTTERY_BOWL = register("pottery_bowl", Item::new, basicItem());

    public static final Item CHERRY_PETAL = register("cherry_petal", Item::new, basicItem());

    public static final Item DRIED_CHERRY_PETAL = register("dried_cherry_petal", Item::new, basicItem());

    public static final Item PITCHER_PLANT = register("pitcher_plant", PitcherPlant::new, basicItem());

    private static ResourceKey<Item> key(String path) {
        return ResourceKey.create(Registries.ITEM, TrailAndTalesDelightMod.id(path));
    }

    public static Item register(String path, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = key(path);
        properties.setId(key);
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties));
    }

    public static Item registerBlock(String path, Block block, BiFunction<Block, Item.Properties, Item> factory, Item.Properties properties) {
        properties.useBlockDescriptionPrefix();
        return registerItemNameBlock(path, block, factory, properties);
    }

    public static Item registerItemNameBlock(String path, Block block, BiFunction<Block, Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = key(path);
        properties.setId(key);
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(block, properties));
    }

    public static void init() {
    }
}
