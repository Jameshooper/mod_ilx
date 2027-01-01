package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.ElectricgroundEntity;
import net.mcreator.modilx.client.model.Modelelectricground;

public class ElectricgroundRenderer extends MobRenderer<ElectricgroundEntity, LivingEntityRenderState, Modelelectricground> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/electriccccop.png");

	public ElectricgroundRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelelectricground(context.bakeLayer(Modelelectricground.LAYER_LOCATION)), 0f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(ElectricgroundEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}