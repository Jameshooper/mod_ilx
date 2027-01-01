package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.PresentEntity;
import net.mcreator.modilx.client.model.Modellahja;

public class PresentRenderer extends MobRenderer<PresentEntity, LivingEntityRenderState, Modellahja> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/lahja.png");

	public PresentRenderer(EntityRendererProvider.Context context) {
		super(context, new Modellahja(context.bakeLayer(Modellahja.LAYER_LOCATION)), 0.6f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(PresentEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}