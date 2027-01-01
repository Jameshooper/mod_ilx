package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;

public class Plus50Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
			_vars.kills = entity.getData(ModIlxModVariables.PLAYER_VARIABLES).kills + 50;
			_vars.markSyncDirty();
		}
	}
}