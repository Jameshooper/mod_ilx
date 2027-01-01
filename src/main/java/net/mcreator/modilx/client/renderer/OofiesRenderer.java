package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.OofiesEntity;
import net.mcreator.modilx.client.model.Modeloofies;

import com.mojang.blaze3d.vertex.PoseStack;

public class OofiesRenderer extends MobRenderer<OofiesEntity, LivingEntityRenderState, Modeloofies> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/oofies.png");

	public OofiesRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeloofies(context.bakeLayer(Modeloofies.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(OofiesEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		poseStack.scale(state.ageScale, state.ageScale, state.ageScale);
	}
}