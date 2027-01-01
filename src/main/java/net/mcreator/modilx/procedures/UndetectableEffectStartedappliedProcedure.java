package net.mcreator.modilx.procedures;

import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class UndetectableEffectStartedappliedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure UndetectableEffectStartedapplied!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		if (entity.isAlive()) {
			for (net.minecraft.entity.MobEntity mob : entity.world.getEntitiesWithinAABB(net.minecraft.entity.MobEntity.class,
					entity.getBoundingBox().grow(64), e -> true)) {
				if (mob.getAttackTarget() == entity) {
					mob.setAttackTarget(null);
				}
			}
		}
	}
}
