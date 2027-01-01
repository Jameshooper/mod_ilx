package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModMobEffects;

public class CooldownPotionStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(ModIlxModVariables.PLAYER_VARIABLES).nocooldownn) {
			if (entity instanceof LivingEntity _entity)
				_entity.removeEffect(ModIlxModMobEffects.COOLDOWN);
		}
	}
}