package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.ConfushionPotionStartedappliedProcedure;
import net.mcreator.modilx.procedures.ConfushionOnPotionActiveTickProcedure;

public class ConfushionMobEffect extends MobEffect {
	public ConfushionMobEffect() {
		super(MobEffectCategory.HARMFUL, -13434676);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		ConfushionPotionStartedappliedProcedure.execute(entity);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		ConfushionOnPotionActiveTickProcedure.execute(level, entity.getX(), entity.getY(), entity.getZ(), entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}