package show.tatd.mod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import show.tatd.mod.init.ModBlock;

// Khối sữa đông: để chỗ tối (độ sáng <= 8) đủ lâu thì thành Bánh phô mai.
// Chú thích (tooltip) chuyển sang BlockItem trong ModItem vì 26.3 Block không còn appendHoverText.
public class CurdBlock extends Block {
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, 600);
    protected static final VoxelShape SHAPE = Block.box(1.0D, 0.0D, 1.0D, 15.0D, 8.0D, 15.0D);

    public CurdBlock(BlockBehaviour.Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(AGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide()) {
            int randomDelay = 600 + level.getRandom().nextInt(120);
            level.scheduleTick(pos, this, randomDelay);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int age = state.getValue(AGE);
        int brightness = level.getMaxLocalRawBrightness(pos);

        if (brightness <= 8) {
            if (age < 600) {
                level.setBlock(pos, state.setValue(AGE, age + 30), 2);
                level.scheduleTick(pos, this, 600);
            } else {
                level.setBlock(pos, ModBlock.CHEESE_WHEEL.defaultBlockState(), 2);
                level.playSound(null, pos, SoundEvents.HONEY_BLOCK.stepSound().orElseThrow().value(), SoundSource.BLOCKS, 0.5F, 1.0F);
            }
        } else {
            level.setBlock(pos, state.setValue(AGE, 0), 2);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (level.getMaxLocalRawBrightness(pos) <= 8 && random.nextFloat() < 0.2F) {
            double x = pos.getX() + 0.5D + (random.nextDouble() * 0.6D - 0.3D);
            double y = pos.getY() + 0.8D;
            double z = pos.getZ() + 0.5D + (random.nextDouble() * 0.6D - 0.3D);
            // 26.3: ParticleTypes.EFFECT cần tham số màu, dùng hạt Sợi nấm (như Phân hữu cơ của FD)
            level.addParticle(ParticleTypes.MYCELIUM, x, y, z, 0.0D, 0.0D, 0.0D);
        }
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
