package com.witheart.chaoshandelight.client.model;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.entity.LionHeadGooseEntity;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.util.List;

/**
 * Model for Chenghai Lion-Head Goose (狮头鹅) featuring an oversized head, forehead knob, and chin dewlap.
 */
public class LionHeadGooseModel extends AgeableListModel<LionHeadGooseEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(ChaoshanDelight.MOD_ID, "lion_head_goose"),
            "main"
    );

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public LionHeadGooseModel(ModelPart root) {
        super(true, 10.0F, 2.0F);
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 12.0F, -5.0F)
        );
        head.addOrReplaceChild(
                "neck",
                CubeListBuilder.create().texOffs(26, 21).addBox(-1.5F, -6.0F, -1.5F, 3.0F, 7.0F, 3.0F),
                PartPose.ZERO
        );
        head.addOrReplaceChild(
                "head_main",
                CubeListBuilder.create().texOffs(0, 21).addBox(-3.0F, -11.0F, -4.0F, 6.0F, 6.0F, 7.0F),
                PartPose.ZERO
        );
        head.addOrReplaceChild(
                "lion_knob",
                CubeListBuilder.create().texOffs(38, 21).addBox(-2.0F, -13.0F, -5.0F, 4.0F, 3.0F, 4.0F),
                PartPose.ZERO
        );
        head.addOrReplaceChild(
                "beak",
                CubeListBuilder.create().texOffs(38, 28).addBox(-2.0F, -8.5F, -7.5F, 4.0F, 2.0F, 4.0F),
                PartPose.ZERO
        );
        head.addOrReplaceChild(
                "dewlap",
                CubeListBuilder.create().texOffs(26, 31).addBox(-1.5F, -6.0F, -4.5F, 3.0F, 3.0F, 3.0F),
                PartPose.ZERO
        );

        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -4.0F, -6.5F, 9.0F, 8.0F, 13.0F),
                PartPose.offset(0.0F, 14.0F, 0.0F)
        );
        body.addOrReplaceChild(
                "tail",
                CubeListBuilder.create().texOffs(44, 0).addBox(-2.5F, -1.5F, 0.0F, 5.0F, 3.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 6.0F, 0.35F, 0.0F, 0.0F)
        );

        root.addOrReplaceChild(
                "left_wing",
                CubeListBuilder.create().texOffs(0, 34).addBox(0.0F, 0.0F, 0.0F, 2.0F, 6.0F, 10.0F),
                PartPose.offset(4.5F, 11.5F, -4.0F)
        );
        root.addOrReplaceChild(
                "right_wing",
                CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-2.0F, 0.0F, 0.0F, 2.0F, 6.0F, 10.0F),
                PartPose.offset(-4.5F, 11.5F, -4.0F)
        );

        PartDefinition leftLeg = root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(24, 38).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offset(2.0F, 18.0F, 0.5F)
        );
        leftLeg.addOrReplaceChild(
                "left_foot",
                CubeListBuilder.create().texOffs(32, 38).addBox(-1.5F, 5.0F, -3.0F, 3.0F, 1.0F, 4.0F),
                PartPose.ZERO
        );

        PartDefinition rightLeg = root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(24, 38).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 5.0F, 2.0F),
                PartPose.offset(-2.0F, 18.0F, 0.5F)
        );
        rightLeg.addOrReplaceChild(
                "right_foot",
                CubeListBuilder.create().texOffs(32, 38).addBox(-1.5F, 5.0F, -3.0F, 3.0F, 1.0F, 4.0F),
                PartPose.ZERO
        );

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    protected Iterable<ModelPart> headParts() {
        return List.of(this.head);
    }

    @Override
    protected Iterable<ModelPart> bodyParts() {
        return List.of(this.body, this.leftWing, this.rightWing, this.leftLeg, this.rightLeg);
    }

    @Override
    public void setupAnim(
            LionHeadGooseEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        this.head.xRot = headPitch * ((float) Math.PI / 180.0F);
        this.head.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.2F * limbSwingAmount;
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.2F * limbSwingAmount;
        float wingFlap = entity.onGround() ? 0.0F : (Mth.sin(ageInTicks * 0.6F) * 0.5F + 0.5F);
        this.leftWing.zRot = -wingFlap;
        this.rightWing.zRot = wingFlap;
    }
}
