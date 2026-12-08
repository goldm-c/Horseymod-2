package chloe.horseymod.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.WaterloggedTransparentBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class TableBlock extends WaterloggedTransparentBlock {
    public TableBlock(Properties properties) {
        super(properties);
    }
//Sorry for this fucking mess
    public static final VoxelShape SHAPE = Shapes.join(
            Shapes.join
                    (Block.box(0, 0, 0, 4, 11, 4),
            Block.box(12, 0, 0, 16, 11, 4), BooleanOp.OR),
            Shapes.join
                    (Shapes.join
                            (Block.box(0, 0, 12, 4, 11, 16),
                                Block.box(12, 0, 12, 16, 11, 16), BooleanOp.OR),
                            Block.box(0, 11, 0, 16, 16, 16), BooleanOp.OR)
        , BooleanOp.OR);
    @Override
    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPE;
    }
}
