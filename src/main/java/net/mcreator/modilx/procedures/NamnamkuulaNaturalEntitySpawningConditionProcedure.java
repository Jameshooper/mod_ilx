package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;

import net.mcreator.modilx.world.KuulapaivanewGameRule;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class NamnamkuulaNaturalEntitySpawningConditionProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure NamnamkuulaNaturalEntitySpawningCondition!");
			return false;
		}
		IWorld world = (IWorld) dependencies.get("world");
		return world.getWorldInfo().getGameRulesInstance().getBoolean(KuulapaivanewGameRule.gamerule);
	}
}
