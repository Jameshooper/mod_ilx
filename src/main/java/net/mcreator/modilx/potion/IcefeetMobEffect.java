package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.IcefeetPotionStartedappliedProcedure;

public class IcefeetMobEffect extends MobEffect {
	public IcefeetMobEffect() {
		super(MobEffectCategory.HARMFUL, -9711873);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		IcefeetPotionStartedappliedProcedure.execute(entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}