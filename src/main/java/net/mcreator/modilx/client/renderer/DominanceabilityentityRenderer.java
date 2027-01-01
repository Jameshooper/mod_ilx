package net.mcreator.modilx.client.renderer;

import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.modilx.entity.DominanceabilityentityEntity;
import net.mcreator.modilx.client.model.Modeldominance_ability;

public class DominanceabilityentityRenderer extends MobRenderer<DominanceabilityentityEntity, LivingEntityRenderState, Modeldominance_ability> {
	private final Identifier entityTexture = Identifier.parse("mod_ilx:textures/entities/dominance_ability_texture.png");

	public DominanceabilityentityRenderer(EntityRendererProvider.Context context) {
		super(context, new Modeldominance_ability(context.bakeLayer(Modeldominance_ability.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public void extractRenderState(DominanceabilityentityEntity entity, LivingEntityRenderState state, float partialTicks) {
		super.extractRenderState(entity, state, partialTicks);
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return entityTexture;
	}
}