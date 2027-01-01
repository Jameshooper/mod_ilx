package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;

public class Plus100Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
			_vars.hits = entity.getData(ModIlxModVariables.PLAYER_VARIABLES).hits + 100;
			_vars.markSyncDirty();
		}
	}
}