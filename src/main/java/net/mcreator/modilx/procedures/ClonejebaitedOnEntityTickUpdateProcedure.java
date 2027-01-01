package net.mcreator.modilx.procedures;

import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class ClonejebaitedOnEntityTickUpdateProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure ClonejebaitedOnEntityTickUpdate!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		if (entity.isAlive()) {
			double yaw = Math.toRadians(entity.rotationYaw);
			double speed = 0.28;
			double vy = entity.getMotion().y;
			if (entity.collidedHorizontally && entity.isOnGround())
				vy = 0.42;
			entity.setMotion(-Math.sin(yaw) * speed, vy, Math.cos(yaw) * speed);
			entity.setSprinting(true);
			// Hyökkäävät mobit ottavat kloonin kohteeksi (2 kertaa sekunnissa)
			if (!entity.world.isRemote() && entity.ticksExisted % 10 == 0) {
				for (net.minecraft.entity.MobEntity mob : entity.world.getEntitiesWithinAABB(net.minecraft.entity.MobEntity.class,
						entity.getBoundingBox().grow(16))) {
					if (mob instanceof net.minecraft.entity.monster.IMob && !(mob instanceof net.minecraft.entity.IAngerable)
							&& mob.getType() != entity.getType() && mob.canEntityBeSeen(entity)) {
						mob.setAttackTarget((net.minecraft.entity.LivingEntity) entity);
					}
				}
			}
			if (!entity.world.isRemote() && entity.ticksExisted > 200)
				entity.remove();
		}
		if (!entity.world.isRemote() && !entity.isAlive()) {
			for (net.minecraft.entity.MobEntity mob : entity.world.getEntitiesWithinAABB(net.minecraft.entity.MobEntity.class,
					entity.getBoundingBox().grow(48))) {
				if (mob.getAttackTarget() == entity)
					mob.setAttackTarget(null);
			}
		}
	}
}
