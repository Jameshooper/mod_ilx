package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

public class PyrophobiaPotionStartedappliedProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ModIlxMod.queueServerWork(2, () -> {
			if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.PYROPHOBIA)) {
				entity.igniteForSeconds(entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.PYROPHOBIA) ? _livEnt.getEffect(ModIlxModMobEffects.PYROPHOBIA).getDuration() : 0);
			}
		});
	}
}