package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.item.ItemStack;

import net.mcreator.modilx.particle.DirctParticle;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class ToolinhandProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Toolinhand!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Toolinhand!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Toolinhand!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Toolinhand!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure Toolinhand!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		if ((itemstack.getOrCreateTag().getString("direction")).equals("x")) {
			world.addParticle(DirctParticle.particle, (x + 2), y, z, 0, 0, 0);
		} else if ((itemstack.getOrCreateTag().getString("direction")).equals("z")) {
			world.addParticle(DirctParticle.particle, x, y, (z + 2), 0, 0, 0);
		} else if ((itemstack.getOrCreateTag().getString("direction")).equals("x_neg")) {
			world.addParticle(DirctParticle.particle, (x - 2), y, z, 0, 0, 0);
		} else {
			world.addParticle(DirctParticle.particle, x, y, (z - 2), 0, 0, 0);
		}
	}
}
