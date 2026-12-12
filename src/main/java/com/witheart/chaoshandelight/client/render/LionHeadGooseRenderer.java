package com.witheart.chaoshandelight.client.render;

import com.witheart.chaoshandelight.ChaoshanDelight;
import com.witheart.chaoshandelight.client.model.LionHeadGooseModel;
import com.witheart.chaoshandelight.entity.LionHeadGooseEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/**
 * Entity renderer for Lion-Head Goose (狮头鹅).
 */
public class LionHeadGooseRenderer extends MobRenderer<LionHeadGooseEntity, LionHeadGooseModel> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(
            ChaoshanDelight.MOD_ID,
            "textures/entity/lion_head_goose.png"
    );
    private static final ResourceLocation BABY_TEXTURE = new ResourceLocation(
            ChaoshanDelight.MOD_ID,
            "textures/entity/lion_head_goose_baby.png"
    );

    public LionHeadGooseRenderer(EntityRendererProvider.Context context) {
        super(context, new LionHeadGooseModel(context.bakeLayer(LionHeadGooseModel.LAYER_LOCATION)), 0.5F);
    }

    @Override
    public ResourceLocation getTextureLocation(LionHeadGooseEntity entity) {
        return entity.isBaby() ? BABY_TEXTURE : TEXTURE;
    }
}
