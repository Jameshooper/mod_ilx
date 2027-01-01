package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class RatskuOnKeyPressedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.RATSKUREPTSKU)) {
			entity.fallDistance = 2;
			entity.setDeltaMovement(new Vec3(0, 0.7, 0));
		}
	}
}