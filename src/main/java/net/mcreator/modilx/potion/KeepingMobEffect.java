package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.KeepingPotionStartedappliedProcedure;

public class KeepingMobEffect extends MobEffect {
	public KeepingMobEffect() {
		super(MobEffectCategory.NEUTRAL, -26880);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		KeepingPotionStartedappliedProcedure.execute(entity.level());
	}
}