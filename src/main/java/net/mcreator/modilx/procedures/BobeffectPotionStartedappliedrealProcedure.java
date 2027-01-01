package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class BobeffectPotionStartedappliedrealProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(
					new MobEffectInstance(MobEffects.BLINDNESS, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.BOBEFFECT) ? _livEnt.getEffect(ModIlxModMobEffects.BOBEFFECT).getDuration() : 0, 1, false, false));
	}
}