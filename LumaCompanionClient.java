package com.luma.companion.client;

import com.luma.companion.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.VillagerResemblingModel;
import net.minecraft.util.Identifier;

public class LumaCompanionClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.LUMA, LumaRenderer::new);
    }

    private static final class LumaRenderer extends MobEntityRenderer<
            com.luma.companion.entity.LumaEntity,
            VillagerResemblingModel<com.luma.companion.entity.LumaEntity>> {

        private static final Identifier TEXTURE = Identifier.ofVanilla("textures/entity/villager/villager.png");

        private LumaRenderer(EntityRendererFactory.Context context) {
            super(context,
                    new VillagerResemblingModel<>(context.getPart(EntityModelLayers.VILLAGER)),
                    0.5F);
        }

        @Override
        public Identifier getTexture(com.luma.companion.entity.LumaEntity entity) {
            return TEXTURE;
        }
    }
}
