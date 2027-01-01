package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.LentamisPotionStartedappliedProcedure;

public class LentamisMobEffect extends MobEffect {
	public LentamisMobEffect() {
		super(MobEffectCategory.NEUTRAL, -3328);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		LentamisPotionStartedappliedProcedure.execute(entity);
	}
}