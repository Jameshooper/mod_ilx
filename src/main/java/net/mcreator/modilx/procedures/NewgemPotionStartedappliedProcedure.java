package net.mcreator.modilx.procedures;

import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class NewgemPotionStartedappliedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure NewgemPotionStartedapplied!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		{
			double _setval = ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
					.orElse(new ModIlxModVariables.PlayerVariables())).gem_maara + 1);
			entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
				capability.gem_maara = _setval;
				capability.syncPlayerVariables(entity);
			});
		}
	}
}
