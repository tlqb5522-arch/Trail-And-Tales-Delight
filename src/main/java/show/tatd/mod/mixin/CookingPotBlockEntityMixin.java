package show.tatd.mod.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import show.tatd.mod.init.ModItem;
import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;

// Nồi nấu bằng gốm (vật phẩm) giữ món ăn như Nồi nấu của FD
@Mixin(CookingPotBlockEntity.class)
public abstract class CookingPotBlockEntityMixin {
    @WrapOperation(method = "getMealFromItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z"))
    private static boolean tatd$getMealFromItem(ItemStack stack, Item item, Operation<Boolean> original) {
        return stack.is(ModItem.POTTERY_COOKING_POT) || original.call(stack, item);
    }

    @WrapOperation(method = "takeServingFromItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z"))
    private static boolean tatd$takeServingFromItem(ItemStack stack, Item item, Operation<Boolean> original) {
        return stack.is(ModItem.POTTERY_COOKING_POT) || original.call(stack, item);
    }

    @WrapOperation(method = "getContainerFromItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z"))
    private static boolean tatd$getContainerFromItem(ItemStack stack, Item item, Operation<Boolean> original) {
        return stack.is(ModItem.POTTERY_COOKING_POT) || original.call(stack, item);
    }
}
