package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;

public class NocooldownProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(ModIlxModVariables.PLAYER_VARIABLES).nocooldownn) {
			{
				ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
				_vars.nocooldownn = false;
				_vars.markSyncDirty();
			}
		} else {
			{
				ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
				_vars.nocooldownn = true;
				_vars.markSyncDirty();
			}
		}
	}
}