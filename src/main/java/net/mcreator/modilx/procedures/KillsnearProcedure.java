package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;

public class KillsnearProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
			_vars.killnearbyentitities = !entity.getData(ModIlxModVariables.PLAYER_VARIABLES).killnearbyentitities;
			_vars.markSyncDirty();
		}
	}
}