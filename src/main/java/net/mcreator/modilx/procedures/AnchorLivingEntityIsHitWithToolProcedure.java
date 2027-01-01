package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class AnchorLivingEntityIsHitWithToolProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure AnchorLivingEntityIsHitWithTool!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure AnchorLivingEntityIsHitWithTool!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		double dx = 0;
		double dy = 0;
		double dz = 0;
		if (itemstack.getOrCreateTag().getBoolean("flingSet")) {
			dx = (itemstack.getOrCreateTag().getDouble("flingX") - entity.getPosX());
			dy = (itemstack.getOrCreateTag().getDouble("flingY") - entity.getPosY());
			dz = (itemstack.getOrCreateTag().getDouble("flingZ") - entity.getPosZ());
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
			double factor = entity.isOnGround() ? 1 + 0.546 * (1 - Math.pow(0.91, ticks - 1)) / 0.09 : (1 - Math.pow(0.91, ticks)) / 0.09;
			double vx = dx / factor;
			double vz = dz / factor;
			// nopeusraja
			double speed = Math.sqrt(vx * vx + vz * vz);
			if (speed > maxSpeed) {
				vx = vx * maxSpeed / speed;
				vz = vz * maxSpeed / speed;
			}
			vy = Math.min(vy, maxSpeed);
			entity.setMotion(vx, vy, vz);
			entity.velocityChanged = true;
		}
	}
}
