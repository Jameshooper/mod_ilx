package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.Humala2OnPotionActiveTickProcedure;

public class Humala2MobEffect extends MobEffect {
	public Humala2MobEffect() {
		super(MobEffectCategory.HARMFUL, -16437760);
	}

	@Override
	public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
		return true;
	}

	@Override
	public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
		Humala2OnPotionActiveTickProcedure.execute(entity);
		return super.applyEffectTick(level, entity, amplifier);
	}
}