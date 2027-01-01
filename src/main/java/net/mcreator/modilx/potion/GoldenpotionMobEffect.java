package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.GoldenpotionPotionStartedappliedProcedure;

public class GoldenpotionMobEffect extends MobEffect {
	public GoldenpotionMobEffect() {
		super(MobEffectCategory.NEUTRAL, -256);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		GoldenpotionPotionStartedappliedProcedure.execute(entity);
	}
}