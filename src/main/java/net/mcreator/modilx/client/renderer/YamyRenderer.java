package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.YamyEntity;
import net.mcreator.modilx.client.model.Modelneon_marble;

public class YamyRenderer extends MobRenderer<YamyEntity, LivingEntityRenderState, Modelneon_marble> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/runyippeee.png");

	public YamyRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelneon_marble(context.bakeLayer(Modelneon_marble.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(YamyEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}