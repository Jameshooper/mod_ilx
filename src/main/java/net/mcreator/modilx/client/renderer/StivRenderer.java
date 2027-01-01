package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.StivEntity;
import net.mcreator.modilx.client.model.Modelstiv;

public class StivRenderer extends MobRenderer<StivEntity, LivingEntityRenderState, Modelstiv> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/steeve.png");

	public StivRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelstiv(context.bakeLayer(Modelstiv.LAYER_LOCATION)), 1.4f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(StivEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}