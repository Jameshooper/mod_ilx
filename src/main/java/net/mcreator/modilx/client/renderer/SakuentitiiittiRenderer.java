package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.GhastRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.model.monster.ghast.GhastModel;
import net.minecraft.client.model.geom.ModelLayers;

import net.mcreator.modilx.entity.SakuentitiiittiEntity;

import com.mojang.blaze3d.vertex.PoseStack;

public class SakuentitiiittiRenderer extends MobRenderer<SakuentitiiittiEntity, GhastRenderState, GhastModel> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/juuu.png");

	public SakuentitiiittiRenderer(EntityRendererProvider.Context context) {
		super(context, new GhastModel(context.bakeLayer(ModelLayers.GHAST)), 0.5f);
	}

	@Override
	public GhastRenderState createRenderState() {
		return new GhastRenderState();
	}

	@Override
	public void extractRenderState(SakuentitiiittiEntity entity, GhastRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(GhastRenderState state) {
		return entityTexture;
	}

	@Override
	protected void scale(GhastRenderState state, PoseStack poseStack) {
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}
}