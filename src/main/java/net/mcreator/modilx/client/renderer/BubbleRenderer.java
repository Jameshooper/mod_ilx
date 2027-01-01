package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.BubbleEntity;
import net.mcreator.modilx.client.model.Modelbubble;

public class BubbleRenderer extends MobRenderer<BubbleEntity, LivingEntityRenderState, Modelbubble> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/bubbleee.png");

	public BubbleRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelbubble(context.bakeLayer(Modelbubble.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(BubbleEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}