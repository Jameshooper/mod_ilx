package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.VessanpytylikavihaEntity;
import net.mcreator.modilx.client.model.Modelvessapytypuorii;

public class VessanpytylikavihaRenderer extends MobRenderer<VessanpytylikavihaEntity, LivingEntityRenderState, Modelvessapytypuorii> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/likapytty.png");

	public VessanpytylikavihaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelvessapytypuorii(context.bakeLayer(Modelvessapytypuorii.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(VessanpytylikavihaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}