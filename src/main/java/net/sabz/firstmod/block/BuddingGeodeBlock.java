package net.sabz.firstmod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

import java.util.function.Supplier;

public class BuddingGeodeBlock extends BuddingAmethystBlock {

    private final Block small;
    private final Block medium;
    private final Block large;
    private final Block cluster;

    public BuddingGeodeBlock(
            Properties properties,
            Block small,
            Block medium,
            Block large,
            Block cluster) {

        super(properties);
        this.small = small;
        this.medium = medium;
        this.large = large;
        this.cluster = cluster;
    }

    @Override
    protected void randomTick(final BlockState state, final ServerLevel level, final BlockPos pos, final RandomSource random) {
        if (random.nextInt(GROWTH_CHANCE) != 0) return;

        Direction dir = Direction.values()[
                random.nextInt(Direction.values().length)];

        BlockPos targetPos = pos.relative(dir);
        BlockState target = level.getBlockState(targetPos);

        Block next = null;

        if (canClusterGrowAtState(target)) {
            next = small;
        } else if (target.is(small)
                && target.getValue(AmethystClusterBlock.FACING) == dir) {
            next = medium;
        } else if (target.is(medium)
                && target.getValue(AmethystClusterBlock.FACING) == dir) {
            next = large;
        } else if (target.is(large)
                && target.getValue(AmethystClusterBlock.FACING) == dir) {
            next = cluster;
        }

        if (next != null) {
            BlockState newState = next.defaultBlockState()
                    .setValue(AmethystClusterBlock.FACING, dir)
                    .setValue(AmethystClusterBlock.WATERLOGGED,
                            target.getFluidState().is(Fluids.WATER));

            level.setBlockAndUpdate(targetPos, newState);
        }

    }
}
