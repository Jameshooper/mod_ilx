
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

import net.mcreator.modilx.entity.SlapthrowentityEntity;

import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class SlapthrowentityRenderer {
	public static class ModelRegisterHandler {
		@SubscribeEvent
		@OnlyIn(Dist.CLIENT)
		public void registerModels(ModelRegistryEvent event) {
			RenderingRegistry.registerEntityRenderingHandler(SlapthrowentityEntity.entity, renderManager -> {
				return new MobRenderer(renderManager, new Modelhorrorhand(), 0.5f) {

					@Override
					public ResourceLocation getEntityTexture(Entity entity) {
						return new ResourceLocation("mod_ilx:textures/slapper2000.png");
					}
				};
			});
		}
	}

	// Made with Blockbench 5.0.4
	// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
	// Paste this class into your mod and generate all required imports
	public static class Modelhorrorhand extends EntityModel<Entity> {
		private final ModelRenderer bb_main;
		private final ModelRenderer cube_r1;

		public Modelhorrorhand() {
			textureWidth = 64;
			textureHeight = 64;
			bb_main = new ModelRenderer(this);
			bb_main.setRotationPoint(0.0F, 24.0F, 0.0F);
			bb_main.setTextureOffset(0, 0).addBox(-6.0F, -14.0F, -1.0F, 12.0F, 14.0F, 2.0F, 0.0F, false);
			bb_main.setTextureOffset(0, 16).addBox(-5.0F, -13.0F, -2.0F, 10.0F, 12.0F, 4.0F, 0.0F, false);
			bb_main.setTextureOffset(28, 0).addBox(0.0F, -24.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F, false);
			bb_main.setTextureOffset(28, 12).addBox(-4.0F, -23.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F, false);
			bb_main.setTextureOffset(28, 24).addBox(-8.0F, -20.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F, false);
			bb_main.setTextureOffset(0, 32).addBox(4.0F, -23.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F, false);
			cube_r1 = new ModelRenderer(this);
			cube_r1.setRotationPoint(6.0F, -7.0F, 0.0F);
			bb_main.addChild(cube_r1);
			setRotationAngle(cube_r1, 0.0F, 0.0F, 0.6981F);
			cube_r1.setTextureOffset(8, 32).addBox(-1.0F, -9.0F, -1.0F, 2.0F, 10.0F, 2.0F, 0.0F, false);
		}

		@Override
		public void setRotationAngles(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
			// previously the render function, render code was moved to a method below
		}

		@Override
		public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red, float green, float blue,
				float alpha) {
			bb_main.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		}

		public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
			modelRenderer.rotateAngleX = x;
			modelRenderer.rotateAngleY = y;
			modelRenderer.rotateAngleZ = z;
		}
	}

}
