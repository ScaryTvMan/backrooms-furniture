package com.backroomsfurniture;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;
import java.util.Map;

/** Builds the four horizontal rotations of a box given for a north-facing block. */
final class Shapes4 {
    static VoxelShape box(double[] b) {
        return b == null ? Shapes.empty() : Block.box(b[0], b[1], b[2], b[3], b[4], b[5]);
    }

    static Map<Direction, VoxelShape> rotations(double[] b) {
        Map<Direction, VoxelShape> map = new EnumMap<>(Direction.class);
        double[] current = b;
        Direction direction = Direction.NORTH;
        for (int i = 0; i < 4; i++) {
            map.put(direction, box(current));
            direction = direction.getClockWise();
            if (current != null) {
                current = new double[]{16 - current[5], current[1], current[0], 16 - current[2], current[4], current[3]};
            }
        }
        return map;
    }
}
