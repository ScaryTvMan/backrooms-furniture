package com.backroomsfurniture;

/** One entry of registry.json. */
public class BlockData {
    public String id, type, sound;
    public float hard, resist, friction;
    public int light, burn, spread;
    public double[] box, outline;
    public boolean full, glass;
    /** Seat height in blocks, or null if the block can't be sat on. */
    public Double seat;
}
