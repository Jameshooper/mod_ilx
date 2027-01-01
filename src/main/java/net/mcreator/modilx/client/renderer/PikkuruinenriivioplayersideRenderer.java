package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.PikkuruinenriivioplayersideEntity;
import net.mcreator.modilx.client.model.Modelpikkuriivio;

public class PikkuruinenriivioplayersideRenderer extends MobRenderer<PikkuruinenriivioplayersideEntity, LivingEntityRenderState, Modelpikkuriivio> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/pikkuriivio.png");

	public PikkuruinenriivioplayersideRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelpikkuriivio(context.bakeLayer(Modelpikkuriivio.LAYER_LOCATION)), 0.4f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(PikkuruinenriivioplayersideEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}