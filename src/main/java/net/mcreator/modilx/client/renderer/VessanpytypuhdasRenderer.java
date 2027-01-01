package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.VessanpytypuhdasEntity;
import net.mcreator.modilx.client.model.Modelvessapyty;

public class VessanpytypuhdasRenderer extends MobRenderer<VessanpytypuhdasEntity, LivingEntityRenderState, Modelvessapyty> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/puhdaspytty.png");

	public VessanpytypuhdasRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelvessapyty(context.bakeLayer(Modelvessapyty.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(VessanpytypuhdasEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}