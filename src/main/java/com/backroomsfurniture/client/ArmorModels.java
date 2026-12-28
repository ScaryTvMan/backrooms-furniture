package com.backroomsfurniture.client;

import com.backroomsfurniture.ArmorData;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.world.entity.LivingEntity;

import java.util.HashMap;
import java.util.Map;

public final class ArmorModels {
    public static HumanoidModel<LivingEntity> create(ArmorData data) {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        PartDefinition root = mesh.getRoot();

        // Replace the vanilla boxes with empty parts at the same pivots.
        Map<String, PartDefinition> bones = new HashMap<>();
        bones.put("head", empty(root, "head", 0, 0));
        empty(root, "hat", 0, 0);
        bones.put("body", empty(root, "body", 0, 0));
        bones.put("right_arm", empty(root, "right_arm", -5, 2));
        bones.put("left_arm", empty(root, "left_arm", 5, 2));
        bones.put("right_leg", empty(root, "right_leg", -1.9F, 12));
        bones.put("left_leg", empty(root, "left_leg", 1.9F, 12));

        int index = 0;
        for (ArmorData.Part p : data.parts) {
            CubeListBuilder cube = CubeListBuilder.create()
                    .texOffs(p.u, p.v)
                    .mirror(p.mirror)
                    .addBox(p.from[0], p.from[1], p.from[2], p.size[0], p.size[1], p.size[2],
                            new CubeDeformation(p.inflate));
            bones.get(p.bone).addOrReplaceChild("cube" + index++, cube,
                    PartPose.offsetAndRotation(p.offset[0], p.offset[1], p.offset[2], p.rot[0], p.rot[1], p.rot[2]));
        }
        return new HumanoidModel<>(LayerDefinition.create(mesh, data.tw, data.th).bakeRoot());
    }

    private static PartDefinition empty(PartDefinition root, String name, float x, float y) {
        return root.addOrReplaceChild(name, CubeListBuilder.create(), PartPose.offset(x, y, 0));
    }
}
