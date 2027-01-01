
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

import net.mcreator.modilx.entity.KarhunrautaclosedEntity;

import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class KarhunrautaclosedRenderer {
	public static class ModelRegisterHandler {
		@SubscribeEvent
		@OnlyIn(Dist.CLIENT)
		public void registerModels(ModelRegistryEvent event) {
			RenderingRegistry.registerEntityRenderingHandler(KarhunrautaclosedEntity.entity, renderManager -> {
				return new MobRenderer(renderManager, new Modelkarhunrautaclose(), 0.5f) {

					@Override
					public ResourceLocation getEntityTexture(Entity entity) {
						return new ResourceLocation("mod_ilx:textures/karhunrauta_texture.png");
					}
				};
			});
		}
	}

	// Made with Blockbench 4.5.2
	// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
	// Paste this class into your mod and generate all required imports
	public static class Modelkarhunrautaclose extends EntityModel<Entity> {
		private final ModelRenderer bottom;
		private final ModelRenderer hammas1;
		private final ModelRenderer hammas2;

		public Modelkarhunrautaclose() {
			textureWidth = 64;
			textureHeight = 64;
			bottom = new ModelRenderer(this);
			bottom.setRotationPoint(0.0F, 24.0F, 0.0F);
			bottom.setTextureOffset(0, 0).addBox(-8.0F, -1.0F, -1.0F, 16.0F, 1.0F, 2.0F, 0.0F, false);
			bottom.setTextureOffset(26, 4).addBox(-8.0F, -1.0F, -6.0F, 2.0F, 1.0F, 5.0F, 0.0F, false);
			bottom.setTextureOffset(23, 22).addBox(-8.0F, -1.0F, 1.0F, 2.0F, 1.0F, 5.0F, 0.0F, false);
			bottom.setTextureOffset(23, 16).addBox(6.0F, -1.0F, 1.0F, 2.0F, 1.0F, 5.0F, 0.0F, false);
			bottom.setTextureOffset(23, 10).addBox(6.0F, -1.0F, -6.0F, 2.0F, 1.0F, 5.0F, 0.0F, false);
			bottom.setTextureOffset(0, 12).addBox(-6.0F, -1.0F, -8.0F, 12.0F, 1.0F, 2.0F, 0.0F, false);
			bottom.setTextureOffset(0, 9).addBox(-6.0F, -1.0F, 6.0F, 12.0F, 1.0F, 2.0F, 0.0F, false);
			bottom.setTextureOffset(23, 24).addBox(6.0F, -1.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			bottom.setTextureOffset(23, 22).addBox(6.0F, -1.0F, 6.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			bottom.setTextureOffset(23, 18).addBox(-7.0F, -1.0F, 6.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			bottom.setTextureOffset(23, 16).addBox(-7.0F, -1.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas1 = new ModelRenderer(this);
			hammas1.setRotationPoint(0.0F, -1.0F, -1.0F);
			bottom.addChild(hammas1);
			setRotationAngle(hammas1, -1.1345F, 0.0F, 0.0F);
			hammas1.setTextureOffset(14, 21).addBox(6.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, 0.0F, false);
			hammas1.setTextureOffset(0, 6).addBox(-6.0F, -1.0F, -7.0F, 12.0F, 1.0F, 2.0F, 0.0F, false);
			hammas1.setTextureOffset(13, 17).addBox(5.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas1.setTextureOffset(9, 17).addBox(3.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas1.setTextureOffset(0, 17).addBox(1.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas1.setTextureOffset(13, 15).addBox(-1.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas1.setTextureOffset(9, 15).addBox(-3.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas1.setTextureOffset(0, 15).addBox(-5.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas1.setTextureOffset(0, 21).addBox(-8.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, 0.0F, false);
			hammas2 = new ModelRenderer(this);
			hammas2.setRotationPoint(0.0F, -1.0F, 1.0F);
			bottom.addChild(hammas2);
			setRotationAngle(hammas2, 2.0071F, 0.0F, 3.1416F);
			hammas2.setTextureOffset(14, 15).addBox(6.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, 0.0F, false);
			hammas2.setTextureOffset(0, 3).addBox(-6.0F, -1.0F, -7.0F, 12.0F, 1.0F, 2.0F, 0.0F, false);
			hammas2.setTextureOffset(0, 23).addBox(-2.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas2.setTextureOffset(13, 21).addBox(0.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas2.setTextureOffset(9, 21).addBox(2.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas2.setTextureOffset(0, 21).addBox(4.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas2.setTextureOffset(9, 23).addBox(-6.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
			hammas2.setTextureOffset(0, 15).addBox(-8.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, 0.0F, false);
			hammas2.setTextureOffset(13, 23).addBox(-4.0F, -2.0F, -7.0F, 1.0F, 1.0F, 1.0F, 0.0F, false);
		}

		@Override
		public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red, float green, float blue,
				float alpha) {
			bottom.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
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
