package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.GoofyspinOnPotionActiveTickProcedure;

public class GoofyspinMobEffect extends MobEffect {
	public GoofyspinMobEffect() {
		super(MobEffectCategory.NEUTRAL, -39424);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		GoofyspinOnPotionActiveTickProcedure.execute(entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}