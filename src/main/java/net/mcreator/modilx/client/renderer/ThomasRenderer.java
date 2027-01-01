package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.ThomasEntity;
import net.mcreator.modilx.client.model.Modelthomas_da_tank;

public class ThomasRenderer extends MobRenderer<ThomasEntity, LivingEntityRenderState, Modelthomas_da_tank> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/thomas.png");

	public ThomasRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelthomas_da_tank(context.bakeLayer(Modelthomas_da_tank.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(ThomasEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}