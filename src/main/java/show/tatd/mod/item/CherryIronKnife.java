package show.tatd.mod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import show.tatd.mod.TrailAndTalesDelightMod;
import vectorwing.farmersdelight.common.item.KnifeItem;
import vectorwing.farmersdelight.common.registry.ModItems;

public class CherryIronKnife extends KnifeItem {
    // 26.3: ToolMaterial là record (khối không rơi đồ, độ bền, tốc độ, sát thương cộng thêm, độ phù phép, tag vật liệu sửa)
    public static final ToolMaterial MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 742, 9.0F, 3.0F, 21,
            TagKey.create(Registries.ITEM, TrailAndTalesDelightMod.id("cherry_iron_knife_repair_materials")));

    public CherryIronKnife(Item.Properties properties) {
        super(properties);
    }

    public static Item.Properties properties() {
        return ModItems.knifeItem(MATERIAL)
                .attributes(KnifeItem.createAttributes(MATERIAL, 1.0F, -2.0F))
                .rarity(Rarity.EPIC);
    }
}
