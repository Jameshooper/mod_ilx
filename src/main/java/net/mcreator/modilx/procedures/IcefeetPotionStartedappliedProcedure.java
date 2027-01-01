package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModMobEffects;

public class IcefeetPotionStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		double slip = 0;
		boolean speed = false;
		slip = entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.ICEFEET) ? _livEnt.getEffect(ModIlxModMobEffects.ICEFEET).getAmplifier() : 0;
		if (entity.getDeltaMovement().z() > 0) {
			if (entity.getDeltaMovement().x() > 0) {
				if (entity.getDeltaMovement().z() < 30) {
					if (entity.getDeltaMovement().x() < 30) {
						entity.setDeltaMovement(new Vec3((entity.getDeltaMovement().x() + slip), 0, (entity.getDeltaMovement().z() + slip)));
					}
				}
			}
		}
	}
}