package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.AchluophobiaPotionStartedappliedProcedure;

public class AchluophobiaMobEffect extends MobEffect {
	public AchluophobiaMobEffect() {
		super(MobEffectCategory.HARMFUL, -16777216);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		AchluophobiaPotionStartedappliedProcedure.execute(entity.level(), entity);
	}
}