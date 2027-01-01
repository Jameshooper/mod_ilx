package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.InstantaneousMobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.ExplosionPotionStartedappliedProcedure;

public class ExplosionPotionEffectMobEffect extends InstantaneousMobEffect {
	public ExplosionPotionEffectMobEffect() {
		super(MobEffectCategory.NEUTRAL, -65536);
	}

	@Override
	public void applyInstantaneousEffect(ServerLevel level, Entity source, Entity indirectSource, LivingEntity entity, int amplifier, double health) {
		ExplosionPotionStartedappliedProcedure.execute(level, entity.getX(), entity.getY(), entity.getZ());
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		ExplosionPotionStartedappliedProcedure.execute(level, entity.getX(), entity.getY(), entity.getZ());
		return super.applyEffectTick(level, entity, amplifier);
	}
}