package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.NogravityPotionStartedappliedProcedure;

public class NogravityMobEffect extends MobEffect {
	public NogravityMobEffect() {
		super(MobEffectCategory.NEUTRAL, -1);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		NogravityPotionStartedappliedProcedure.execute(entity);
	}
}