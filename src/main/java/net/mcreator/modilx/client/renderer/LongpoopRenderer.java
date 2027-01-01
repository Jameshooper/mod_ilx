package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.LongpoopEntity;
import net.mcreator.modilx.client.model.Modellongpoop;

public class LongpoopRenderer extends MobRenderer<LongpoopEntity, LivingEntityRenderState, Modellongpoop> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/loooong_poop.png");

	public LongpoopRenderer(EntityRendererProvider.Context context) {
		super(context, new Modellongpoop(context.bakeLayer(Modellongpoop.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(LongpoopEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}