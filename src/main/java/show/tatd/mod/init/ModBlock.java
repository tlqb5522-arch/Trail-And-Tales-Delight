package show.tatd.mod.init;

import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import show.tatd.mod.TrailAndTalesDelightMod;
import show.tatd.mod.block.BuddingLanternFruitBlock;
import show.tatd.mod.block.CheeseBlock;
import show.tatd.mod.block.CherryCakeBlock;
import show.tatd.mod.block.CookedSnifferEggBlock;
import show.tatd.mod.block.CurdBlock;
import show.tatd.mod.block.LanternFruitVineBlock;
import show.tatd.mod.block.MudStoveBlock;
import show.tatd.mod.block.SnifferEggshell;
import show.tatd.mod.block.StuffedSnifferEggBlock;
import vectorwing.farmersdelight.common.block.CookingPotBlock;
import vectorwing.farmersdelight.common.block.PieBlock;

public class ModBlock {
    //Feast Food
    public static final Block COOKED_SNIFFER_EGG_BLOCK = register("cooked_sniffer_egg_block",
            properties -> new CookedSnifferEggBlock(properties, () -> ModItem.FRIED_SNIFFER_EGG, true),
            BlockBehaviour.Properties.ofFullCopy(Blocks.SNIFFER_EGG));

    public static final Block STUFFED_SNIFFER_EGG_BLOCK = register("stuffed_sniffer_egg_block",
            properties -> new StuffedSnifferEggBlock(properties, () -> ModItem.STUFFED_SNIFFER_EGG, true),
            BlockBehaviour.Properties.ofFullCopy(Blocks.SNIFFER_EGG));

    //Cake&Pie
    public static final Block CHERRY_CHEESE_PIE = register("cherry_cheese_pie",
            properties -> new PieBlock(properties, () -> ModItem.CHERRY_CHEESE_PIE_SLICE),
            BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE));

    public static final Block CHERRY_CAKE = register("cherry_cake",
            properties -> new CherryCakeBlock(properties, () -> ModItem.CHERRY_CAKE_SLICE),
            BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE));

    public static final Block CHEESE_WHEEL = register("cheese_wheel",
            properties -> new CheeseBlock(properties, () -> ModItem.CHEESE_SLICE),
            BlockBehaviour.Properties.ofFullCopy(Blocks.HONEY_BLOCK).strength(0.5F, 6.0F));

    //Crop
    public static final Block BUDDING_LANTERN_FRUIT_CROP = register("budding_lantern_fruit",
            BuddingLanternFruitBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).mapColor(MapColor.PLANT));

    public static final Block LANTERN_FRUIT_CROP = register("lantern_fruits",
            LanternFruitVineBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.WHEAT).mapColor(MapColor.PLANT));

    //Tool
    public static final Block POTTERY_COOKING_POT = register("pottery_cooking_pot",
            CookingPotBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DIRT)
                    .strength(0.2F, 6.0F)
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.DECORATED_POT));

    public static final Block MUD_STOVE = register("mud_stove",
            MudStoveBlock::new,
            BlockBehaviour.Properties.of()
                    .lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 15 : 0)
                    .strength(2f, 5f)
                    .requiresCorrectToolForDrops()
                    .sound(net.minecraft.world.level.block.sounds.BlockSoundSets.MUD));

    //Crate
    public static final Block LANTERN_FRUIT_CRATE = register("lantern_fruit_crate",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD));

    public static final Block PITCHER_TARO_CRATE = register("pitcher_taro_crate",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0F, 3.0F).sound(net.minecraft.world.level.block.sounds.BlockSoundSets.WOOD));

    //Basic Block
    public static final Block SNIFFER_EGGSHELL = register("sniffer_eggshell",
            SnifferEggshell::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.SNIFFER_EGG));

    public static final Block CURD_BLOCK = register("curd_block",
            CurdBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.HONEY_BLOCK).strength(0.5F, 6.0F));

    public static Block register(String name, Function<BlockBehaviour.Properties, Block> factory, BlockBehaviour.Properties properties) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, TrailAndTalesDelightMod.id(name));
        properties.setId(key);
        return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties));
    }

    public static void init() {
    }
}
