package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.ToxiphobiaOnPotionActiveTickProcedure;

public class ToxiphobiaMobEffect extends MobEffect {
	public ToxiphobiaMobEffect() {
		super(MobEffectCategory.HARMFUL, -16777216);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		ToxiphobiaOnPotionActiveTickProcedure.execute(entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}