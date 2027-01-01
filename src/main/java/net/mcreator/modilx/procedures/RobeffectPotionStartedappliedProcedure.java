package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class RobeffectPotionStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(
					new MobEffectInstance(MobEffects.INVISIBILITY, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.ROBEFFECT) ? _livEnt.getEffect(ModIlxModMobEffects.ROBEFFECT).getDuration() : 0, 1, false, false));
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(
					new MobEffectInstance(MobEffects.RESISTANCE, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.ROBEFFECT) ? _livEnt.getEffect(ModIlxModMobEffects.ROBEFFECT).getDuration() : 0, 88, false, false));
	}
}