package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.UndetectableEffectStartedappliedProcedure;

public class UndetectableMobEffect extends MobEffect {
	public UndetectableMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -52);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		UndetectableEffectStartedappliedProcedure.execute(entity);
	}
}