package show.tatd.mod.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import vectorwing.farmersdelight.common.block.StoveBlock;

// Bếp bùn: dùng nguyên StoveBlock của FD (khói, lửa, tiếng lách tách, StoveBlockEntity)
public class MudStoveBlock extends StoveBlock {
    public MudStoveBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }
}
