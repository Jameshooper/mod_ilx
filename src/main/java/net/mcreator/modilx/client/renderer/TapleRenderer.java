package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.TapleEntity;
import net.mcreator.modilx.client.model.Modeltaple;

public class TapleRenderer extends MobRenderer<TapleEntity, LivingEntityRenderState, Modeltaple> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/aple.png");

	public TapleRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeltaple(context.bakeLayer(Modeltaple.LAYER_LOCATION)), 0.8f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(TapleEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}