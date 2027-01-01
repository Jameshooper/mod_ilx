package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.KuulapaivaPotionStartedappliedProcedure;

public class KuulapaivaMobEffect extends MobEffect {
	public KuulapaivaMobEffect() {
		super(MobEffectCategory.NEUTRAL, -4543059);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		KuulapaivaPotionStartedappliedProcedure.execute(entity.level());
	}
}