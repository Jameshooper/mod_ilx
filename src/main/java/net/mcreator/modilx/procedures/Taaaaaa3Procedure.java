package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class Taaaaaa3Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.RATSKUREPTSKU, 60, 1));
		if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.CHEST, 20, 1, false, false));
		if (entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(ModIlxModMobEffects.HELMET)) {
			if (entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(ModIlxModMobEffects.LEG)) {
				if (entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(ModIlxModMobEffects.BOOT)) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 60, 2));
				}
			}
		}
	}
}