package net.mcreator.modilx.procedures;

import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class KillsnearProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Killsnear!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		{
			boolean _setval = (!(entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
					.orElse(new ModIlxModVariables.PlayerVariables())).killnearbyentitities);
			entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.killnearbyentitities = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}
