
package net.mcreator.modilx.entity.renderer;

import net.mcreator.modilx.entity.ClonejebaitedEntity;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.player.AbstractClientPlayerEntity;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.entity.EntityRendererManager;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.model.PlayerModel;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ResourceLocation;

import com.mojang.blaze3d.matrix.MatrixStack;

import java.util.UUID;

@OnlyIn(Dist.CLIENT)
public class ClonejebaitedRenderer {
    public static class ModelRegisterHandler {
        @SubscribeEvent
        @OnlyIn(Dist.CLIENT)
        public void registerModels(ModelRegistryEvent event) {
            RenderingRegistry.registerEntityRenderingHandler(ClonejebaitedEntity.entity, renderManager -> {
                MobRenderer customRender = new SkinRenderer(renderManager);
                return customRender;
            });
        }
    }

    @OnlyIn(Dist.CLIENT)
    private static class SkinRenderer extends MobRenderer<MobEntity, PlayerModel<MobEntity>> {
        private final PlayerModel<MobEntity> wide;
        private final PlayerModel<MobEntity> slim = new PlayerModel<>(0f, true);

        SkinRenderer(EntityRendererManager manager) {
            super(manager, new PlayerModel<>(0f, false), 0.5f);
            this.wide = this.entityModel;
        }

        private AbstractClientPlayerEntity getOwner(MobEntity entity) {
            if (entity.getCustomName() == null) return null;
            try {
                UUID id = UUID.fromString(entity.getCustomName().getString());
                PlayerEntity player = entity.world.getPlayerByUuid(id);
                return player instanceof AbstractClientPlayerEntity ? (AbstractClientPlayerEntity) player : null;
            } catch (IllegalArgumentException e) {
                return null;
            }
        }

        @Override
        public void render(MobEntity entity, float yaw, float partialTicks, MatrixStack stack, IRenderTypeBuffer buffer, int light) {
            AbstractClientPlayerEntity owner = getOwner(entity);
            this.entityModel = owner != null && owner.getSkinType().equals("slim") ? slim : wide;
            super.render(entity, yaw, partialTicks, stack, buffer, light);
        }

        @Override
        protected void preRenderCallback(MobEntity entity, MatrixStack stack, float partialTicks) {
            stack.scale(0.9375f, 0.9375f, 0.9375f); // sama koko kuin pelaajalla
        }

        @Override
        protected boolean canRenderName(MobEntity entity) {
            return false; // piilottaa nimen
        }

        @Override
        public ResourceLocation getEntityTexture(MobEntity entity) {
            AbstractClientPlayerEntity owner = getOwner(entity);
            return owner != null ? owner.getLocationSkin() : DefaultPlayerSkin.getDefaultSkinLegacy();
        }
    }
}