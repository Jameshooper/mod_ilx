package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.Gem2Entity;
import net.mcreator.modilx.client.model.Modelgemi;

public class Gem2Renderer extends MobRenderer<Gem2Entity, LivingEntityRenderState, Modelgemi> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/gemi2.png");

	public Gem2Renderer(EntityRendererProvider.Context context) {
		super(context, new Modelgemi(context.bakeLayer(Modelgemi.LAYER_LOCATION)), 0.4f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(Gem2Entity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}