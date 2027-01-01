package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.VessanpytylikainenEntity;
import net.mcreator.modilx.client.model.Modelvessapyty;

public class VessanpytylikainenRenderer extends MobRenderer<VessanpytylikainenEntity, LivingEntityRenderState, Modelvessapyty> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/likapytty.png");

	public VessanpytylikainenRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelvessapyty(context.bakeLayer(Modelvessapyty.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(VessanpytylikainenEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}