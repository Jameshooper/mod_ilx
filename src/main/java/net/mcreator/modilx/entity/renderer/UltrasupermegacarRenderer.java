
package net.mcreator.modilx.entity.renderer;

import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.client.renderer.entity.MobRenderer;

import net.mcreator.modilx.entity.UltrasupermegacarEntity;

import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class UltrasupermegacarRenderer {
	public static class ModelRegisterHandler {
		@SubscribeEvent
		@OnlyIn(Dist.CLIENT)
		public void registerModels(ModelRegistryEvent event) {
			RenderingRegistry.registerEntityRenderingHandler(UltrasupermegacarEntity.entity, renderManager -> {
				return new MobRenderer(renderManager, new Modeluoltraaaa(), 0.5f) {

					@Override
					public ResourceLocation getEntityTexture(Entity entity) {
						return new ResourceLocation("mod_ilx:textures/prooooo_auto.png");
					}
				};
			});
		}
	}

	// Made with Blockbench 4.8.1
	// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
	// Paste this class into your mod and generate all required imports
	public static class Modeluoltraaaa extends EntityModel<Entity> {
		private final ModelRenderer main;
		private final ModelRenderer wheels;

		public Modeluoltraaaa() {
			textureWidth = 256;
			textureHeight = 256;
			main = new ModelRenderer(this);
			main.setRotationPoint(0.0F, 24.0F, 0.0F);
			main.setTextureOffset(0, 0).addBox(-8.0F, -16.0F, -29.0F, 16.0F, 14.0F, 51.0F, 0.0F, false);
			main.setTextureOffset(0, 65).addBox(-9.0F, -28.0F, -16.0F, 17.0F, 13.0F, 20.0F, 0.0F, false);
			main.setTextureOffset(20, 24).addBox(2.0F, -14.0F, -30.0F, 4.0F, 4.0F, 2.0F, 0.0F, false);
			main.setTextureOffset(12, 0).addBox(-8.0F, -14.0F, -30.0F, 4.0F, 4.0F, 2.0F, 0.0F, false);
			wheels = new ModelRenderer(this);
			wheels.setRotationPoint(0.0F, 24.0F, 0.0F);
			wheels.setTextureOffset(24, 0).addBox(8.0F, -8.0F, 10.0F, 2.0F, 8.0F, 8.0F, 0.0F, false);
			wheels.setTextureOffset(0, 16).addBox(8.0F, -8.0F, -22.0F, 2.0F, 8.0F, 8.0F, 0.0F, false);
			wheels.setTextureOffset(12, 8).addBox(-10.0F, -8.0F, -22.0F, 2.0F, 8.0F, 8.0F, 0.0F, false);
			wheels.setTextureOffset(0, 0).addBox(-10.0F, -8.0F, 7.0F, 2.0F, 8.0F, 8.0F, 0.0F, false);
		}

		@Override
		public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red, float green, float blue,
				float alpha) {
			main.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			wheels.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		}

		public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
			modelRenderer.rotateAngleX = x;
			modelRenderer.rotateAngleY = y;
			modelRenderer.rotateAngleZ = z;
		}

		public void setRotationAngles(Entity e, float f, float f1, float f2, float f3, float f4) {

			this.wheels.rotateAngleX = f2;
		}
	}

}
