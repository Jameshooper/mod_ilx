package net.mcreator.modilx.procedures;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.GameRules;

import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class SlaproyalePlayerLeavesDimensionProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure SlaproyalePlayerLeavesDimension!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		ModIlxModVariables.WorldVariables.get(world).entititiesalive = 0;
		ModIlxModVariables.WorldVariables.get(world).syncData(world);
		if (world instanceof World) {
			((World) world).getGameRules().get(GameRules.DO_MOB_SPAWNING).set((true), ((World) world).getServer());
		}
	}
}
