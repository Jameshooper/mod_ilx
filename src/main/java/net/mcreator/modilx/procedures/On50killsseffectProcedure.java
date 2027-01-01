package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;

import net.mcreator.modilx.world.Disable50killsScreenGameRule;
import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class On50killsseffectProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure On50killsseffect!");
			return false;
		}
		IWorld world = (IWorld) dependencies.get("world");
		return ModIlxModVariables.WorldVariables.get(world).on50kills
				&& !world.getWorldInfo().getGameRulesInstance().getBoolean(Disable50killsScreenGameRule.gamerule);
	}
}
