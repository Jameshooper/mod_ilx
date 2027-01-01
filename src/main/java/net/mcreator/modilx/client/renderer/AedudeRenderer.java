package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.AedudeEntity;
import net.mcreator.modilx.client.model.Modelaedude;

public class AedudeRenderer extends MobRenderer<AedudeEntity, LivingEntityRenderState, Modelaedude> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/aetexture.png");

	public AedudeRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelaedude(context.bakeLayer(Modelaedude.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(AedudeEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}