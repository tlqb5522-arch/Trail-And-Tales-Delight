package show.tatd.mod.mixin;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import show.tatd.mod.init.ModItem;
import vectorwing.farmersdelight.common.block.entity.CookingPotBlockEntity;
import vectorwing.farmersdelight.common.item.component.ItemStackWrapper;
import vectorwing.farmersdelight.common.registry.ModDataComponents;

// Nồi nấu bằng gốm (vật phẩm) giữ món ăn như Nồi nấu của FD.
// Chèn vào đầu ba hàm tĩnh, làm y như FD nhưng cho vật phẩm của mình (không bám vào lời gọi ItemStack.is bên trong).
@Mixin(CookingPotBlockEntity.class)
public abstract class CookingPotBlockEntityMixin {
    @Inject(method = "getMealFromItem", at = @At("HEAD"), cancellable = true)
    private static void tatd$getMealFromItem(ItemStack cookingPotStack, CallbackInfoReturnable<ItemStack> cir) {
        if (cookingPotStack.is(ModItem.POTTERY_COOKING_POT)) {
            cir.setReturnValue(cookingPotStack.getOrDefault(ModDataComponents.MEAL.get(), ItemStackWrapper.EMPTY).getStack());
        }
    }

    @Inject(method = "takeServingFromItem", at = @At("HEAD"), cancellable = true)
    private static void tatd$takeServingFromItem(ItemStack cookingPotStack, CallbackInfo ci) {
        if (cookingPotStack.is(ModItem.POTTERY_COOKING_POT)) {
            ItemStack mealStack = cookingPotStack.getOrDefault(ModDataComponents.MEAL.get(), ItemStackWrapper.EMPTY).getStack();
            mealStack.shrink(1);
            cookingPotStack.set(ModDataComponents.MEAL.get(), new ItemStackWrapper(mealStack));
            ci.cancel();
        }
    }

    @Inject(method = "getContainerFromItem", at = @At("HEAD"), cancellable = true)
    private static void tatd$getContainerFromItem(ItemStack cookingPotStack, CallbackInfoReturnable<ItemStack> cir) {
        if (cookingPotStack.is(ModItem.POTTERY_COOKING_POT)) {
            cir.setReturnValue(cookingPotStack.getOrDefault(ModDataComponents.CONTAINER.get(), ItemStackWrapper.EMPTY).getStack());
        }
    }
}
