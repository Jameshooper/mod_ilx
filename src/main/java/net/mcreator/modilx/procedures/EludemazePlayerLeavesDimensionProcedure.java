package net.mcreator.modilx.procedures;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.GameRules;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class EludemazePlayerLeavesDimensionProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure EludemazePlayerLeavesDimension!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		if (world instanceof World) {
			((World) world).getGameRules().get(GameRules.DO_MOB_SPAWNING).set((false), ((World) world).getServer());
		}
	}
}
