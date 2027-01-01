package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.GOLMEMEMEMEMEMMMEntity;
import net.mcreator.modilx.client.model.Modelgooooolmbutpro;

public class GOLMEMEMEMEMEMMMRenderer extends MobRenderer<GOLMEMEMEMEMEMMMEntity, LivingEntityRenderState, Modelgooooolmbutpro> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/golmefleelilooo.png");

	public GOLMEMEMEMEMEMMMRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelgooooolmbutpro(context.bakeLayer(Modelgooooolmbutpro.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(GOLMEMEMEMEMEMMMEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}