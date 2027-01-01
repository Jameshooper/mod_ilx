package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class ReaperdisplaypaklyProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.REAPERPOTION);
	}
}