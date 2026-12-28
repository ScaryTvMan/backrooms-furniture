package com.backroomsfurniture;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.state.BlockState;

/** The connecting walls. They behave like fences: they join each other and solid blocks. */
public class DecorWallBlock extends FenceBlock {
    private final BlockData data;

    public DecorWallBlock(Properties properties, BlockData data) {
        super(properties);
        this.data = data;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction face) {
        return data.burn;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction face) {
        return data.spread;
    }
}
