package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.LarryEntity;
import net.mcreator.modilx.client.model.Modellarry2;

public class LarryRenderer extends MobRenderer<LarryEntity, LivingEntityRenderState, Modellarry2> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/a9e8ef0f.png");

	public LarryRenderer(EntityRendererProvider.Context context) {
		super(context, new Modellarry2(context.bakeLayer(Modellarry2.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(LarryEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}