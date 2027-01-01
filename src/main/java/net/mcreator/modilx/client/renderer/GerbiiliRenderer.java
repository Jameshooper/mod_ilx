package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.GerbiiliEntity;
import net.mcreator.modilx.client.model.Modelgerbiilit;

public class GerbiiliRenderer extends MobRenderer<GerbiiliEntity, LivingEntityRenderState, Modelgerbiilit> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/gerbilalert.png");

	public GerbiiliRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelgerbiilit(context.bakeLayer(Modelgerbiilit.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(GerbiiliEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}