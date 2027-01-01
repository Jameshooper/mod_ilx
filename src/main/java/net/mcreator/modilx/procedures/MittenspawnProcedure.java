package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;

import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class MittenspawnProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Mittenspawn!");
			return false;
		}
		IWorld world = (IWorld) dependencies.get("world");
		return ModIlxModVariables.WorldVariables.get(world).joul;
	}
}
