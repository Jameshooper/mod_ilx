package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;

public class NewgemPotionStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		{
			ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
			_vars.gem_maara = entity.getData(ModIlxModVariables.PLAYER_VARIABLES).gem_maara + 1;
			_vars.markSyncDirty();
		}
	}
}