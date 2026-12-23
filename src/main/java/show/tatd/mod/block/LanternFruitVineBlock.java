package show.tatd.mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import show.tatd.mod.init.ModItem;
import vectorwing.farmersdelight.common.block.TomatoBlock;
import vectorwing.farmersdelight.common.registry.ModSounds;

// Dây Quả đèn lồng: dựa trên TomatoBlock của FD 26.3 (mọc, leo Dây thừng, Bột xương),
// chỉ đổi đồ thu hoạch, hạt giống và cách leo dây (vẫn dùng trạng thái ropelogged vì không có khối treo riêng).
public class LanternFruitVineBlock extends TomatoBlock {
    public LanternFruitVineBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        int age = state.getValue(getAgeProperty());
        if (age == getMaxAge()) {
            int quantity = 1 + level.getRandom().nextInt(2);
            popResource(level, pos, new ItemStack(ModItem.LANTERN_FRUIT, quantity));
            level.playSound(null, pos, ModSounds.BLOCK_TOMATOES_PICK_TOMATOES.get(), SoundSource.BLOCKS, 1.0F, 0.8F + level.getRandom().nextFloat() * 0.4F);
            if (level.getRandom().nextFloat() < 0.05F) {
                popResource(level, pos, new ItemStack(ModItem.GOLDEN_LANTERN_FRUIT));
                level.playSound(null, pos, SoundEvents.AMETHYST_BLOCK.placeSound().orElseThrow().value(), SoundSource.BLOCKS, 1.0F, 0.8F + level.getRandom().nextFloat() * 0.4F);
            }
            level.setBlock(pos, state.setValue(getAgeProperty(), 0), 2);
            return InteractionResult.SUCCESS;
        }
        return super.useWithoutItem(state, level, pos, player, hit);
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItem.LANTERN_FRUIT_SEEDS;
    }

    @Override
    @Nullable
    public BlockState getClimbingState(BlockState stateAbove) {
        if (this.canClimbBlock(stateAbove)) {
            return this.defaultBlockState().setValue(ROPELOGGED, true);
        }
        return null;
    }
}
