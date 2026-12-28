package com.backroomsfurniture;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** A decoration with no orientation. */
public class DecorBlock extends Block {
    private final BlockData data;
    private final VoxelShape outline, collision;

    public DecorBlock(Properties properties, BlockData data) {
        super(properties);
        this.data = data;
        this.outline = Shapes4.box(data.outline);
        this.collision = Shapes4.box(data.box);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return outline;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return collision;
    }

    /** Hides the faces between two neighbouring blocks of the same glass. */
    @Override
    public boolean skipRendering(BlockState state, BlockState neighbour, Direction side) {
        return data.glass && neighbour.is(this);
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
