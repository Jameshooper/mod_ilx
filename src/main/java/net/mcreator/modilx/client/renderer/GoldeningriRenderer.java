package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.GoldeningriEntity;
import net.mcreator.modilx.client.model.Modelingri;

public class GoldeningriRenderer extends MobRenderer<GoldeningriEntity, LivingEntityRenderState, Modelingri> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/gold.png");

	public GoldeningriRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelingri(context.bakeLayer(Modelingri.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(GoldeningriEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}