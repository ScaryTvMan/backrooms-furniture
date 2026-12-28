package com.backroomsfurniture;

import java.util.List;

public class ArmorData {
    public String id, slot;
    public int defense, durability, tw, th;
    public List<Part> parts;

    public static class Part {
        public String bone;
        public int u, v;
        public boolean mirror;
        public float inflate;
        public float[] offset, rot, from, size;
    }
}
