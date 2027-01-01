package net.mcreator.modilx.procedures;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.component.DataComponents;

public class AnchorLivingEntityIsHitWithToolProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double dx = 0;
		double dy = 0;
		double dz = 0;
		if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getBooleanOr("flingSet", false)) {
			dx = itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("flingX", 0) - entity.getX();
			dy = itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("flingY", 0) - entity.getY();
			dz = itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getDoubleOr("flingZ", 0) - entity.getZ();
			double maxSpeed = 4.0; // nopeusraja
			double dist = Math.sqrt(dx * dx + dz * dz);
			// lentoaika tickeinä: pidempi matka = pidempi lento
			int ticks = (int) Math.max(10, Math.min(40, 8 + dist * 0.6));
			// pystynopeus, joka huomioi painovoiman
			double vy = (dy + 3.92 * ticks) * 0.02 / (1 - Math.pow(0.98, ticks)) - 3.92;
			while (vy < 0.35 && ticks < 100) {
				ticks++;
				vy = (dy + 3.92 * ticks) * 0.02 / (1 - Math.pow(0.98, ticks)) - 3.92;
			}
			// vaakanopeus, joka huomioi ilmanvastuksen ja maan kitkan
			double factor = entity.onGround() ? 1 + 0.546 * (1 - Math.pow(0.91, ticks - 1)) / 0.09 : (1 - Math.pow(0.91, ticks)) / 0.09;
			double vx = dx / factor;
			double vz = dz / factor;
			// nopeusraja
			double speed = Math.sqrt(vx * vx + vz * vz);
			if (speed > maxSpeed) {
				vx = vx * maxSpeed / speed;
				vz = vz * maxSpeed / speed;
			}
			vy = Math.min(vy, maxSpeed);
			entity.setDeltaMovement(vx, vy, vz);
			entity.syncVelocity = true;
		}
	}
}