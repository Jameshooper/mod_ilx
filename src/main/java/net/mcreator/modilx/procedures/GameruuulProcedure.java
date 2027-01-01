package net.mcreator.modilx.procedures;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;

import net.mcreator.modilx.world.CanstealkillsGameRule;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class GameruuulProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Gameruuul!");
			return false;
		}
		IWorld world = (IWorld) dependencies.get("world");
		if (world instanceof World) {
			((World) world).getGameRules().get(CanstealkillsGameRule.gamerule)
					.set((!world.getWorldInfo().getGameRulesInstance().getBoolean(CanstealkillsGameRule.gamerule)), ((World) world).getServer());
		}
		return world.getWorldInfo().getGameRulesInstance().getBoolean(CanstealkillsGameRule.gamerule);
	}
}
