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
 * Refined Chenghai Lion-Head Goose (狮头鹅) model (~1.45 blocks tall) with long S-curved neck,
 * sculpted chest, layered wings, big head, double-tier forehead knob, cheek pouches, and hanging dewlap.
 */
public class LionHeadGooseModel extends AgeableListModel<LionHeadGooseEntity> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(ChaoshanDelight.MOD_ID, "lion_head_goose"),
            "main"
    );

    private final ModelPart head;
    private final ModelPart neckLower;
    private final ModelPart neckUpper;
    private final ModelPart headPivot;
    private final ModelPart beakLower;
    private final ModelPart cheekLeft;
    private final ModelPart cheekRight;
    private final ModelPart lionKnobBase;
    private final ModelPart lionKnobCrest;
    private final ModelPart dewlapUpper;
    private final ModelPart dewlapLower;
    private final ModelPart body;
    private final ModelPart leftWing;
    private final ModelPart rightWing;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public LionHeadGooseModel(ModelPart root) {
        super(true, 10.5F, 2.0F);
        this.head = root.getChild("head");
        this.neckLower = this.head.getChild("neck_lower");
        this.neckUpper = this.neckLower.getChild("neck_upper");
        this.headPivot = this.neckUpper.getChild("head_pivot");
        this.beakLower = this.headPivot.getChild("beak_lower");
        this.cheekLeft = this.headPivot.getChild("cheek_left");
        this.cheekRight = this.headPivot.getChild("cheek_right");
        this.lionKnobBase = this.headPivot.getChild("lion_knob_base");
        this.lionKnobCrest = this.headPivot.getChild("lion_knob_crest");
        this.dewlapUpper = this.headPivot.getChild("dewlap_upper");
        this.dewlapLower = this.headPivot.getChild("dewlap_lower");
        this.body = root.getChild("body");
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        // Body (y=11.5..18.5) with proud rounded chest, rump, and two-segment upturned tail
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -3.5F, -6.5F, 9.0F, 7.0F, 13.0F),
                PartPose.offset(0.0F, 15.0F, 0.0F)
        );
        body.addOrReplaceChild(
                "chest",
                CubeListBuilder.create().texOffs(44, 0).addBox(-3.5F, -3.0F, -9.0F, 7.0F, 6.0F, 3.0F),
                PartPose.ZERO
        );
        body.addOrReplaceChild(
                "rump",
                CubeListBuilder.create().texOffs(44, 9).addBox(-3.5F, -3.0F, 6.0F, 7.0F, 5.0F, 3.0F),
                PartPose.ZERO
        );
        PartDefinition tailBase = body.addOrReplaceChild(
                "tail_base",
                CubeListBuilder.create().texOffs(64, 0).addBox(-2.5F, -1.0F, 0.0F, 5.0F, 2.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, -2.0F, 8.5F, 0.35F, 0.0F, 0.0F)
        );
        tailBase.addOrReplaceChild(
                "tail_tip",
                CubeListBuilder.create().texOffs(64, 6).addBox(-1.5F, -0.5F, 0.0F, 3.0F, 1.0F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -0.5F, 3.5F, 0.20F, 0.0F, 0.0F)
        );

        // Long S-curved neck (2 segments, ~9 units tall) + sculpted Lion-Head Goose head
        PartDefinition headRoot = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 13.0F, -7.0F)
        );
        PartDefinition neckLower = headRoot.addOrReplaceChild(
                "neck_lower",
                CubeListBuilder.create().texOffs(0, 20).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 5.5F, 3.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.22F, 0.0F, 0.0F)
        );
        PartDefinition neckUpper = neckLower.addOrReplaceChild(
                "neck_upper",
                CubeListBuilder.create().texOffs(12, 20).addBox(-1.5F, -5.0F, -1.5F, 3.0F, 5.5F, 3.0F),
                PartPose.offsetAndRotation(0.0F, -4.6F, 0.0F, -0.25F, 0.0F, 0.0F)
        );
        PartDefinition headPivot = neckUpper.addOrReplaceChild(
                "head_pivot",
                CubeListBuilder.create().texOffs(24, 20).addBox(-2.5F, -4.2F, -4.0F, 5.0F, 5.0F, 6.0F),
                PartPose.offsetAndRotation(0.0F, -4.8F, 0.0F, 0.03F, 0.0F, 0.0F)
        );
        headPivot.addOrReplaceChild(
                "cheek_left",
                CubeListBuilder.create().texOffs(46, 20).addBox(2.2F, -2.5F, -3.2F, 1.0F, 3.0F, 3.0F),
                PartPose.ZERO
        );
        headPivot.addOrReplaceChild(
                "cheek_right",
                CubeListBuilder.create().texOffs(46, 20).mirror().addBox(-3.2F, -2.5F, -3.2F, 1.0F, 3.0F, 3.0F),
                PartPose.ZERO
        );
        headPivot.addOrReplaceChild(
                "lion_knob_base",
                CubeListBuilder.create().texOffs(54, 20).addBox(-2.0F, -5.8F, -5.2F, 4.0F, 3.0F, 3.0F),
                PartPose.ZERO
        );
        headPivot.addOrReplaceChild(
                "lion_knob_crest",
                CubeListBuilder.create().texOffs(68, 20).addBox(-1.5F, -7.0F, -4.7F, 3.0F, 2.0F, 2.0F),
                PartPose.ZERO
        );
        headPivot.addOrReplaceChild(
                "beak_upper",
                CubeListBuilder.create().texOffs(54, 26).addBox(-1.5F, -2.8F, -7.5F, 3.0F, 2.0F, 4.0F),
                PartPose.ZERO
        );
        headPivot.addOrReplaceChild(
                "beak_lower",
                CubeListBuilder.create().texOffs(68, 26).addBox(-1.0F, -1.0F, -7.0F, 2.0F, 1.0F, 3.0F),
                PartPose.ZERO
        );
        headPivot.addOrReplaceChild(
                "dewlap_upper",
                CubeListBuilder.create().texOffs(0, 32).addBox(-1.5F, -0.4F, -4.5F, 3.0F, 3.0F, 3.0F),
                PartPose.ZERO
        );
        headPivot.addOrReplaceChild(
                "dewlap_lower",
                CubeListBuilder.create().texOffs(12, 32).addBox(-1.0F, 2.0F, -3.5F, 2.0F, 2.5F, 2.0F),
                PartPose.ZERO
        );

        // Layered folded wings with primary tips
        PartDefinition leftWing = root.addOrReplaceChild(
                "left_wing",
                CubeListBuilder.create().texOffs(82, 0).addBox(0.0F, 0.0F, 0.0F, 2.0F, 6.0F, 10.0F),
                PartPose.offset(4.5F, 12.2F, -4.5F)
        );
        leftWing.addOrReplaceChild(
                "left_wing_tip",
                CubeListBuilder.create().texOffs(82, 16).addBox(0.3F, 1.5F, 9.2F, 1.0F, 4.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.10F, 0.0F, 0.0F)
        );
        PartDefinition rightWing = root.addOrReplaceChild(
                "right_wing",
                CubeListBuilder.create().texOffs(82, 0).mirror().addBox(-2.0F, 0.0F, 0.0F, 2.0F, 6.0F, 10.0F),
                PartPose.offset(-4.5F, 12.2F, -4.5F)
        );
        rightWing.addOrReplaceChild(
                "right_wing_tip",
                CubeListBuilder.create().texOffs(82, 16).mirror().addBox(-1.3F, 1.5F, 9.2F, 1.0F, 4.0F, 4.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.10F, 0.0F, 0.0F)
        );

        // Feathered thighs, orange shanks, and webbed feet touching ground at y=24
        PartDefinition leftLeg = root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(24, 34).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.5F, 3.0F),
                PartPose.offset(2.2F, 18.0F, 0.5F)
        );
        leftLeg.addOrReplaceChild(
                "left_shank",
                CubeListBuilder.create().texOffs(36, 34).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 3.5F, 2.0F),
                PartPose.ZERO
        );
        leftLeg.addOrReplaceChild(
                "left_foot",
                CubeListBuilder.create().texOffs(44, 34).addBox(-2.0F, 5.0F, -3.5F, 4.0F, 1.0F, 5.0F),
                PartPose.ZERO
        );

        PartDefinition rightLeg = root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(24, 34).addBox(-1.5F, -0.5F, -1.5F, 3.0F, 2.5F, 3.0F),
                PartPose.offset(-2.2F, 18.0F, 0.5F)
        );
        rightLeg.addOrReplaceChild(
                "right_shank",
                CubeListBuilder.create().texOffs(36, 34).addBox(-1.0F, 1.5F, -1.0F, 2.0F, 3.5F, 2.0F),
                PartPose.ZERO
        );
        rightLeg.addOrReplaceChild(
                "right_foot",
                CubeListBuilder.create().texOffs(44, 34).addBox(-2.0F, 5.0F, -3.5F, 4.0F, 1.0F, 5.0F),
                PartPose.ZERO
        );

        return LayerDefinition.create(mesh, 128, 64);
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
        boolean baby = entity.isBaby();
        this.cheekLeft.visible = !baby;
        this.cheekRight.visible = !baby;
        this.lionKnobBase.visible = !baby;
        this.lionKnobCrest.visible = !baby;
        this.dewlapUpper.visible = !baby;
        this.dewlapLower.visible = !baby;

        this.headPivot.xRot = 0.03F + headPitch * ((float) Math.PI / 180.0F);
        this.headPivot.yRot = netHeadYaw * ((float) Math.PI / 180.0F);
        this.leftLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.15F * limbSwingAmount;
        this.rightLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float) Math.PI) * 1.15F * limbSwingAmount;

        boolean angryCharge = !baby && entity.isAngry();
        boolean airborne = !entity.onGround();
        boolean flapping = entity.isFlappingWings();

        if (angryCharge) {
            this.neckLower.xRot = 0.72F;
            this.neckUpper.xRot = -0.35F;
            this.beakLower.xRot = 0.22F + Mth.abs(Mth.sin(ageInTicks * 0.55F)) * 0.20F;
            float flap = 1.05F + Mth.sin(ageInTicks * 1.15F) * 0.48F;
            this.leftWing.zRot = -flap;
            this.rightWing.zRot = flap;
            this.leftWing.yRot = -0.26F;
            this.rightWing.yRot = 0.26F;
        } else if (airborne) {
            this.neckLower.xRot = 0.30F;
            this.neckUpper.xRot = -0.25F;
            this.beakLower.xRot = 0.0F;
            float flap = 1.15F + Mth.sin(ageInTicks * 1.05F) * 0.50F;
            this.leftWing.zRot = -flap;
            this.rightWing.zRot = flap;
            this.leftWing.yRot = -0.15F;
            this.rightWing.yRot = 0.15F;
        } else if (flapping) {
            this.neckLower.xRot = 0.28F + Mth.sin(ageInTicks * 0.6F) * 0.06F;
            this.neckUpper.xRot = -0.22F;
            this.beakLower.xRot = 0.12F;
            float flap = 0.92F + Mth.sin(ageInTicks * 1.35F) * 0.46F;
            this.leftWing.zRot = -flap;
            this.rightWing.zRot = flap;
            this.leftWing.yRot = -0.20F;
            this.rightWing.yRot = 0.20F;
        } else {
            this.neckLower.xRot = 0.22F + Mth.sin(ageInTicks * 0.08F) * 0.04F;
            this.neckUpper.xRot = -0.25F;
            this.beakLower.xRot = 0.0F;
            this.leftWing.zRot = 0.0F;
            this.rightWing.zRot = 0.0F;
            this.leftWing.yRot = 0.0F;
            this.rightWing.yRot = 0.0F;
        }
    }
}
