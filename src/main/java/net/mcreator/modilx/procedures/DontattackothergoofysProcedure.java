package net.mcreator.modilx.procedures;

import net.minecraft.entity.Entity;

import net.mcreator.modilx.entity.GoofyhelperEntity;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class DontattackothergoofysProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Dontattackothergoofys!");
			return false;
		}
		Entity entity = (Entity) dependencies.get("entity");
		return !(entity instanceof GoofyhelperEntity.CustomEntity);
	}
}
