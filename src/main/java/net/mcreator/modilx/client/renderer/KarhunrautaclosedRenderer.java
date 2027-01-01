package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.KarhunrautaclosedEntity;
import net.mcreator.modilx.client.model.Modelkarhunrautaclose;

public class KarhunrautaclosedRenderer extends MobRenderer<KarhunrautaclosedEntity, LivingEntityRenderState, Modelkarhunrautaclose> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/karhunrauta_texture.png");

	public KarhunrautaclosedRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelkarhunrautaclose(context.bakeLayer(Modelkarhunrautaclose.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(KarhunrautaclosedEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}