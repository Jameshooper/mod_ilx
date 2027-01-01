package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.BeachballentityEntity;
import net.mcreator.modilx.client.model.Modelbeachballentity;

public class BeachballentityRenderer extends MobRenderer<BeachballentityEntity, LivingEntityRenderState, Modelbeachballentity> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/texturebeachbal.png");

	public BeachballentityRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelbeachballentity(context.bakeLayer(Modelbeachballentity.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BeachballentityEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}