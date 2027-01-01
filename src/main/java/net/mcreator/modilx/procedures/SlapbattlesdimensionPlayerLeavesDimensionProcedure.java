package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;

import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class SlapbattlesdimensionPlayerLeavesDimensionProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure SlapbattlesdimensionPlayerLeavesDimension!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		ModIlxModVariables.WorldVariables.get(world).joul = (false);
		ModIlxModVariables.WorldVariables.get(world).syncData(world);
	}
}
