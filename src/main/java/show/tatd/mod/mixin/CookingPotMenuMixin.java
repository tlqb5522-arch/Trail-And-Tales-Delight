package show.tatd.mod.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.MenuType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import show.tatd.mod.init.ModBlock;
import vectorwing.farmersdelight.common.block.entity.container.CookingPotMenu;

// Giao diện Nồi nấu của FD vẫn mở được khi khối là Nồi nấu bằng gốm
@Mixin(CookingPotMenu.class)
public abstract class CookingPotMenuMixin extends AbstractContainerMenu {
    @Shadow
    @Final
    private ContainerLevelAccess canInteractWithCallable;

    protected CookingPotMenuMixin(MenuType<?> menuType, int containerId) {
        super(menuType, containerId);
    }

    @Inject(method = "stillValid", at = @At("HEAD"), cancellable = true)
    private void tatd$stillValid(Player player, CallbackInfoReturnable<Boolean> cir) {
        if (stillValid(canInteractWithCallable, player, ModBlock.POTTERY_COOKING_POT)) {
            cir.setReturnValue(true);
        }
    }
}
