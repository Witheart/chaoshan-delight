package com.witheart.chaoshandelight.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.client.StickyTeethClientState;
import com.witheart.chaoshandelight.registry.ModEffects;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

/**
 * Renders white sugar crumbs around a player's mouth while affected by Sticky Teeth (粘牙).
 */
public class StickyTeethMouthLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation(ChaoshanDelight.MOD_ID, "sticky_teeth_mouth"),
            "main"
    );
    private static final ResourceLocation MOUTH_TEXTURE = new ResourceLocation(
            ChaoshanDelight.MOD_ID,
            "textures/entity/sticky_teeth_mouth.png"
    );

    private final ModelPart mouthHead;

    public StickyTeethMouthLayer(
            RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent,
            ModelPart root
    ) {
        super(parent);
        this.mouthHead = root.getChild("head");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.56F)),
                PartPose.ZERO
        );
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void render(
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            AbstractClientPlayer player,
            float limbSwing,
            float limbSwingAmount,
            float partialTick,
            float ageInTicks,
            float netHeadYaw,
            float headPitch
    ) {
        if (player.isInvisible()) {
            return;
        }
        if (!player.hasEffect(ModEffects.STICKY_TEETH.get()) && !StickyTeethClientState.has(player.getUUID())) {
            return;
        }

        this.mouthHead.copyFrom(this.getParentModel().head);
        VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityTranslucent(MOUTH_TEXTURE));
        this.mouthHead.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
    }
}
