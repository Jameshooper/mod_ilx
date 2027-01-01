
package net.mcreator.modilx.entity.renderer;

import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.model.ModelRenderer;
import net.minecraft.client.renderer.entity.model.EntityModel;
import net.minecraft.client.renderer.entity.MobRenderer;

import net.mcreator.modilx.entity.GOLMEMEMEMEMEMMMEntity;

import com.mojang.blaze3d.vertex.IVertexBuilder;
import com.mojang.blaze3d.matrix.MatrixStack;

@OnlyIn(Dist.CLIENT)
public class GOLMEMEMEMEMEMMMRenderer {
	public static class ModelRegisterHandler {
		@SubscribeEvent
		@OnlyIn(Dist.CLIENT)
		public void registerModels(ModelRegistryEvent event) {
			RenderingRegistry.registerEntityRenderingHandler(GOLMEMEMEMEMEMMMEntity.entity, renderManager -> {
				return new MobRenderer(renderManager, new Modelgooooolmbutpro(), 0.5f) {

					@Override
					public ResourceLocation getEntityTexture(Entity entity) {
						return new ResourceLocation("mod_ilx:textures/golmefleelilooo.png");
					}
				};
			});
		}
	}

	// Made with Blockbench 4.10.3
	// Exported for Minecraft version 1.15 - 1.16 with MCP mappings
	// Paste this class into your mod and generate all required imports
	public static class Modelgooooolmbutpro extends EntityModel<Entity> {
		private final ModelRenderer jalat2;
		private final ModelRenderer kaadet;
		private final ModelRenderer jalat1;
		private final ModelRenderer bb_main;

		public Modelgooooolmbutpro() {
			textureWidth = 128;
			textureHeight = 128;
			jalat2 = new ModelRenderer(this);
			jalat2.setRotationPoint(8.0F, 24.0F, 0.0F);
			jalat2.setTextureOffset(0, 56).addBox(-19.0F, -13.0F, -5.0F, 5.0F, 13.0F, 6.0F, 0.0F, false);
			kaadet = new ModelRenderer(this);
			kaadet.setRotationPoint(-6.0F, 12.0F, 0.0F);
			kaadet.setTextureOffset(30, 30).addBox(-11.0F, -18.0F, -1.0F, 7.0F, 18.0F, 8.0F, 0.0F, false);
			kaadet.setTextureOffset(0, 30).addBox(15.0F, -18.0F, -1.0F, 7.0F, 18.0F, 8.0F, 0.0F, false);
			jalat1 = new ModelRenderer(this);
			jalat1.setRotationPoint(8.0F, 24.0F, 0.0F);
			jalat1.setTextureOffset(54, 50).addBox(-3.0F, -13.0F, 0.0F, 5.0F, 13.0F, 6.0F, 0.0F, false);
			bb_main = new ModelRenderer(this);
			bb_main.setRotationPoint(0.0F, 24.0F, 0.0F);
			bb_main.setTextureOffset(0, 0).addBox(-10.0F, -32.0F, -5.0F, 19.0F, 20.0F, 10.0F, 0.0F, false);
			bb_main.setTextureOffset(0, 0).addBox(-2.0F, -22.0F, -1.0F, 3.0F, 1.0F, 2.0F, 0.0F, false);
		}

		@Override
		public void render(MatrixStack matrixStack, IVertexBuilder buffer, int packedLight, int packedOverlay, float red, float green, float blue,
				float alpha) {
			jalat2.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			kaadet.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			jalat1.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
			bb_main.render(matrixStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
		}

		public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
			modelRenderer.rotateAngleX = x;
			modelRenderer.rotateAngleY = y;
			modelRenderer.rotateAngleZ = z;
		}

		public void setRotationAngles(Entity e, float f, float f1, float f2, float f3, float f4) {

			this.jalat2.rotateAngleX = MathHelper.cos(f * 1.0F) * -1.0F * f1;
			this.jalat1.rotateAngleX = MathHelper.cos(f * 1.0F) * 1.0F * f1;
			this.kaadet.rotateAngleY = MathHelper.cos(f * 0.6662F) * f1;
			this.bb_main.rotateAngleY = f2 / 20.f;
		}
	}

}
