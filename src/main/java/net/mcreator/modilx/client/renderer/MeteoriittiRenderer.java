package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.MeteoriittiEntity;
import net.mcreator.modilx.client.model.Modelgoldenball;

public class MeteoriittiRenderer extends MobRenderer<MeteoriittiEntity, LivingEntityRenderState, Modelgoldenball> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/meteorititexture.png");

	public MeteoriittiRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelgoldenball(context.bakeLayer(Modelgoldenball.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(MeteoriittiEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}