package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.PyrophobiaPotionStartedappliedProcedure;

public class PyrophobiaMobEffect extends MobEffect {
	public PyrophobiaMobEffect() {
		super(MobEffectCategory.HARMFUL, -16777216);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		PyrophobiaPotionStartedappliedProcedure.execute(entity.level(), entity);
	}
}