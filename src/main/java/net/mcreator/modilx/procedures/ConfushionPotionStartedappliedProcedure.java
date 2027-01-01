package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class ConfushionPotionStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(
					new MobEffectInstance(MobEffects.NAUSEA, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CONFUSHION) ? _livEnt.getEffect(ModIlxModMobEffects.CONFUSHION).getDuration() : 0, 45, false, false));
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(
					new MobEffectInstance(MobEffects.NIGHT_VISION, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CONFUSHION) ? _livEnt.getEffect(ModIlxModMobEffects.CONFUSHION).getDuration() : 0, 1, false, false));
		if (!(entity instanceof Player)) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(
						new MobEffectInstance(MobEffects.WEAKNESS, entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.CONFUSHION) ? _livEnt.getEffect(ModIlxModMobEffects.CONFUSHION).getDuration() : 0, 1, false, false));
		}
	}
}