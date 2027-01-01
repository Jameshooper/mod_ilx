package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

public class UndetectableEffectStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.isAlive()) {
			for (net.minecraft.world.entity.Mob mob : entity.level().getEntitiesOfClass(net.minecraft.world.entity.Mob.class, entity.getBoundingBox().inflate(64), e -> true)) {
				if (mob.getTarget() == entity) {
					mob.setTarget(null);
				}
			}
		}
	}
}