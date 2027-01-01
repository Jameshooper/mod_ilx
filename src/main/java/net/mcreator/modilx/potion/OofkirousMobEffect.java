package net.mcreator.modilx.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.modilx.procedures.OofkirousPotionStartedappliedProcedure;

public class OofkirousMobEffect extends MobEffect {
	public OofkirousMobEffect() {
		super(MobEffectCategory.HARMFUL, -256);
	}

	@Override
	public void onEffectStarted(LivingEntity entity, int amplifier) {
		OofkirousPotionStartedappliedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ(), entity);
	}
}