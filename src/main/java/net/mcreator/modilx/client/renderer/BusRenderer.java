package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.BusEntity;
import net.mcreator.modilx.client.model.Modelbus13;

public class BusRenderer extends MobRenderer<BusEntity, LivingEntityRenderState, Modelbus13> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/lintuhytti.png");

	public BusRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelbus13(context.bakeLayer(Modelbus13.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BusEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}