package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

public class ClonejebaitedOnEntityTickUpdateProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.isAlive()) {
			double yaw = Math.toRadians(entity.getYRot());
			double speed = 0.28;
			double vy = entity.getDeltaMovement().y;
			if (entity.horizontalCollision && entity.onGround())
				vy = 0.42;
			entity.setDeltaMovement(-Math.sin(yaw) * speed, vy, Math.cos(yaw) * speed);
			entity.setSprinting(true);
			// Hyökkäävät mobit ottavat kloonin kohteeksi (2 kertaa sekunnissa)
			if (!entity.level().isClientSide() && entity.tickCount % 10 == 0 && entity instanceof net.minecraft.world.entity.LivingEntity target) {
				for (net.minecraft.world.entity.Mob mob : entity.level().getEntitiesOfClass(net.minecraft.world.entity.Mob.class, entity.getBoundingBox().inflate(16))) {
					if (mob instanceof net.minecraft.world.entity.monster.Enemy && !(mob instanceof net.minecraft.world.entity.NeutralMob) && mob.getType() != entity.getType() && mob.hasLineOfSight(entity)) {
						mob.setTarget(target);
					}
				}
			}
			if (!entity.level().isClientSide() && entity.tickCount > 200)
				entity.discard();
		}
		if (!entity.level().isClientSide() && !entity.isAlive()) {
			for (net.minecraft.world.entity.Mob mob : entity.level().getEntitiesOfClass(net.minecraft.world.entity.Mob.class, entity.getBoundingBox().inflate(48))) {
				if (mob.getTarget() == entity)
					mob.setTarget(null);
			}
		}
	}
}