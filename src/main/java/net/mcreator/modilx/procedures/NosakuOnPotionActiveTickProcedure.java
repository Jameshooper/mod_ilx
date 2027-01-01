package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class NosakuOnPotionActiveTickProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.SAKULUS)) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(ModIlxModMobEffects.SAKULUS);
		}
	}
}