package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.GasgasPotionStartedappliedProcedure;

public class GasgasMobEffect extends MobEffect {
	public GasgasMobEffect() {
		super(MobEffectCategory.NEUTRAL, -3368704);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		GasgasPotionStartedappliedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
	}
}