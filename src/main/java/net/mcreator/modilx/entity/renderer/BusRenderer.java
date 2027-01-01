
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

import net.mcreator.modilx.entity.BusEntity;

import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class BusRenderer {
	public static class ModelRegisterHandler {
		@SubscribeEvent
		@OnlyIn(Dist.CLIENT)
		public void registerModels(ModelRegistryEvent event) {
			RenderingRegistry.registerEntityRenderingHandler(BusEntity.entity, renderManager -> {
				return new MobRenderer(renderManager, new Modelbus13(), 0.5f) {

					@Override
					public ResourceLocation getEntityTexture(Entity entity) {
						return new ResourceLocation("mod_ilx:textures/lintuhytti.png");
					}
				};
			});
		}
	}

	// Made with Blockbench 4.6.5
	// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
	// Paste this class into your mod and generate all required imports
	public static class Modelbus13 extends EntityModel<Entity> {
		private final ModelRenderer rengas4;
		private final ModelRenderer rengas3;
		private final ModelRenderer rengas2;
		private final ModelRenderer rengas1;
		private final ModelRenderer bb_main;

		public Modelbus13() {
			textureWidth = 512;
			textureHeight = 512;
			rengas4 = new ModelRenderer(this);
			rengas4.setRotationPoint(0.0F, 24.0F, 0.0F);
			rengas4.setTextureOffset(30, 48).addBox(18.0F, -10.0F, 50.0F, 7.0F, 16.0F, 16.0F, 0.0F, false);
			rengas3 = new ModelRenderer(this);
			rengas3.setRotationPoint(0.0F, 24.0F, 0.0F);
			rengas3.setTextureOffset(0, 32).addBox(18.0F, -10.0F, -60.0F, 7.0F, 16.0F, 16.0F, 0.0F, false);
			rengas2 = new ModelRenderer(this);
			rengas2.setRotationPoint(0.0F, 24.0F, 0.0F);
			rengas2.setTextureOffset(30, 16).addBox(-25.0F, -10.0F, -60.0F, 7.0F, 16.0F, 16.0F, 0.0F, false);
			rengas1 = new ModelRenderer(this);
			rengas1.setRotationPoint(0.0F, 24.0F, 0.0F);
			rengas1.setTextureOffset(0, 0).addBox(-25.0F, -10.0F, 51.0F, 7.0F, 16.0F, 16.0F, 0.0F, false);
			bb_main = new ModelRenderer(this);
			bb_main.setRotationPoint(0.0F, 24.0F, 0.0F);
			bb_main.setTextureOffset(0, 0).addBox(-24.0F, -47.0F, -68.0F, 48.0F, 47.0F, 143.0F, 0.0F, false);
		}

		@Override
		public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red, float green, float blue,
				float alpha) {
			rengas4.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			rengas3.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			rengas2.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			rengas1.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			bb_main.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		}

		public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
			modelRenderer.rotateAngleX = x;
			modelRenderer.rotateAngleY = y;
			modelRenderer.rotateAngleZ = z;
		}

		public void setRotationAngles(Entity e, float f, float f1, float f2, float f3, float f4) {

		}
	}

}
