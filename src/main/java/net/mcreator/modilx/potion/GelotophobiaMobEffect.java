package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.GelotophobiaPotionStartedappliedProcedure;

public class GelotophobiaMobEffect extends MobEffect {
	public GelotophobiaMobEffect() {
		super(MobEffectCategory.HARMFUL, -16777216);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		GelotophobiaPotionStartedappliedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
	}
}