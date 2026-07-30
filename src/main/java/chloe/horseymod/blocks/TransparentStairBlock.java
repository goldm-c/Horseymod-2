package chloe.horseymod.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;

public class TransparentStairBlock extends StairBlock {
    /**
     * Access widened by fabric-transitive-access-wideners-v1 to accessible
     *
     * @param baseState
     * @param properties
     */
    public TransparentStairBlock(BlockState baseState, Properties properties) {
        super(baseState, properties);
    }
    @Override
    protected boolean skipRendering(final BlockState state, final BlockState neighborState, final Direction direction) {
        return neighborState.is(this) || super.skipRendering(state, neighborState, direction);
    }

    private boolean checkForSkipRendering(final BlockState state, final BlockState neighborState, final Direction direction) {
        return true; //TODO: This
    }

    @Override
    protected float getShadeBrightness(final BlockState state, final BlockGetter level, final BlockPos pos) {
        return 1.0F;
    }

    @Override
    protected boolean propagatesSkylightDown(final BlockState state) {
        return true;
    }
}
