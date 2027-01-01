package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.PikkuruinenriivioEntity;
import net.mcreator.modilx.client.model.Modelpikkuriivio;

public class PikkuruinenriivioRenderer extends MobRenderer<PikkuruinenriivioEntity, LivingEntityRenderState, Modelpikkuriivio> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/pikkuriivio.png");

	public PikkuruinenriivioRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelpikkuriivio(context.bakeLayer(Modelpikkuriivio.LAYER_LOCATION)), 0.4f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(PikkuruinenriivioEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}