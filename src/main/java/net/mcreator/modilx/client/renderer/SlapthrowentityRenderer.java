package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.SlapthrowentityEntity;
import net.mcreator.modilx.client.model.Modelhorrorhand;

public class SlapthrowentityRenderer extends MobRenderer<SlapthrowentityEntity, LivingEntityRenderState, Modelhorrorhand> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/slapper2000.png");

	public SlapthrowentityRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelhorrorhand(context.bakeLayer(Modelhorrorhand.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(SlapthrowentityEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}