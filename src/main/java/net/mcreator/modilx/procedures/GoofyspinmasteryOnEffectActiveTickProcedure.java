package net.mcreator.modilx.procedures;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class GoofyspinmasteryOnEffectActiveTickProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure GoofyspinmasteryOnEffectActiveTick!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		entity.rotationYaw = (float) ((entity.rotationYaw + 40));
		entity.setRenderYawOffset(entity.rotationYaw);
		entity.prevRotationYaw = entity.rotationYaw;
		if (entity instanceof LivingEntity) {
			((LivingEntity) entity).prevRenderYawOffset = entity.rotationYaw;
			((LivingEntity) entity).rotationYawHead = entity.rotationYaw;
			((LivingEntity) entity).prevRotationYawHead = entity.rotationYaw;
		}
		entity.rotationPitch = (float) ((entity.rotationPitch));
		if (entity instanceof net.minecraft.entity.LivingEntity) {
			net.minecraft.entity.LivingEntity e = (net.minecraft.entity.LivingEntity) entity;
			e.rotationYaw += 40f;
			e.rotationYawHead = e.rotationYaw;
			e.renderYawOffset = e.rotationYaw;
			e.fallDistance = 0; // ei putoamisvahinkoa
			if (Math.random() < 0.15) {
				e.setMotion((Math.random() - 0.5) * 1.6, 0.4, (Math.random() - 0.5) * 1.6);
				e.velocityChanged = true;
			}
		}
	}
}
