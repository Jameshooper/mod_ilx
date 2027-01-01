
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

import net.mcreator.modilx.entity.TripmineentityEntity;

import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class TripmineentityRenderer {
	public static class ModelRegisterHandler {
		@SubscribeEvent
		@OnlyIn(Dist.CLIENT)
		public void registerModels(ModelRegistryEvent event) {
			RenderingRegistry.registerEntityRenderingHandler(TripmineentityEntity.entity, renderManager -> {
				return new MobRenderer(renderManager, new Modeltripmine6(), 0.3f) {

					@Override
					public ResourceLocation getEntityTexture(Entity entity) {
						return new ResourceLocation("mod_ilx:textures/subspacetripminetexture.png");
					}
				};
			});
		}
	}

	// Made with Blockbench 4.8.1
	// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
	// Paste this class into your mod and generate all required imports
	public static class Modeltripmine6 extends EntityModel<Entity> {
		private final ModelRenderer bone;
		private final ModelRenderer bone2;
		private final ModelRenderer bone3;
		private final ModelRenderer bone4;
		private final ModelRenderer bb_main;

		public Modeltripmine6() {
			textureWidth = 64;
			textureHeight = 64;
			bone = new ModelRenderer(this);
			bone.setRotationPoint(0.0F, 24.0F, 0.0F);
			bone.setTextureOffset(20, 10).addBox(-6.0F, -2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
			bone.setTextureOffset(0, 13).addBox(4.0F, -2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
			bone.setTextureOffset(10, 10).addBox(4.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
			bone.setTextureOffset(10, 4).addBox(-6.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
			bone2 = new ModelRenderer(this);
			bone2.setRotationPoint(0.0F, 14.0F, 0.0F);
			bone2.setTextureOffset(10, 0).addBox(-6.0F, -2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
			bone2.setTextureOffset(0, 9).addBox(4.0F, -2.0F, -6.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
			bone2.setTextureOffset(0, 4).addBox(4.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
			bone2.setTextureOffset(0, 0).addBox(-6.0F, -2.0F, 4.0F, 2.0F, 2.0F, 2.0F, 0.0F, false);
			bone3 = new ModelRenderer(this);
			bone3.setRotationPoint(-5.0F, 17.0F, 5.0F);
			bone3.setTextureOffset(0, 27).addBox(0.0F, -3.0F, -10.0F, 1.0F, 8.0F, 1.0F, 0.0F, false);
			bone3.setTextureOffset(24, 21).addBox(0.0F, -3.0F, -1.0F, 1.0F, 8.0F, 1.0F, 0.0F, false);
			bone3.setTextureOffset(20, 4).addBox(1.0F, -4.0F, -1.0F, 8.0F, 1.0F, 1.0F, 0.0F, false);
			bone3.setTextureOffset(20, 2).addBox(1.0F, 5.0F, -1.0F, 8.0F, 1.0F, 1.0F, 0.0F, false);
			bone3.setTextureOffset(20, 0).addBox(1.0F, 5.0F, -10.0F, 8.0F, 1.0F, 1.0F, 0.0F, false);
			bone3.setTextureOffset(12, 19).addBox(1.0F, -4.0F, -10.0F, 8.0F, 1.0F, 1.0F, 0.0F, false);
			bone3.setTextureOffset(10, 10).addBox(0.0F, -4.0F, -9.0F, 1.0F, 1.0F, 8.0F, 0.0F, false);
			bone3.setTextureOffset(10, 1).addBox(0.0F, 5.0F, -9.0F, 1.0F, 1.0F, 8.0F, 0.0F, false);
			bone4 = new ModelRenderer(this);
			bone4.setRotationPoint(4.0F, 17.0F, 5.0F);
			bone4.setTextureOffset(20, 21).addBox(0.0F, -3.0F, -10.0F, 1.0F, 8.0F, 1.0F, 0.0F, false);
			bone4.setTextureOffset(16, 21).addBox(0.0F, -3.0F, -1.0F, 1.0F, 8.0F, 1.0F, 0.0F, false);
			bone4.setTextureOffset(0, 9).addBox(0.0F, -4.0F, -9.0F, 1.0F, 1.0F, 8.0F, 0.0F, false);
			bone4.setTextureOffset(0, 0).addBox(0.0F, 5.0F, -9.0F, 1.0F, 1.0F, 8.0F, 0.0F, false);
			bb_main = new ModelRenderer(this);
			bb_main.setRotationPoint(0.0F, 24.0F, 0.0F);
			bb_main.setTextureOffset(0, 19).addBox(-2.0F, -8.0F, -2.0F, 4.0F, 4.0F, 4.0F, 0.0F, false);
		}

		@Override
		public void setRotationAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			// previously the render function, render code was moved to a method below
		}

		@Override
		public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red, float green, float blue,
				float alpha) {
			bone.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			bone2.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			bone3.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			bone4.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			bb_main.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		}

		public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
			modelRenderer.rotateAngleX = x;
			modelRenderer.rotateAngleY = y;
			modelRenderer.rotateAngleZ = z;
		}
	}

}
