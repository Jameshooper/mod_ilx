package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.KarhunrautaEntity;
import net.mcreator.modilx.client.model.Modelkarhunrauta;

public class KarhunrautaRenderer extends MobRenderer<KarhunrautaEntity, LivingEntityRenderState, Modelkarhunrauta> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/karhunrauta_texture.png");

	public KarhunrautaRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelkarhunrauta(context.bakeLayer(Modelkarhunrauta.LAYER_LOCATION)), 0.4f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(KarhunrautaEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}