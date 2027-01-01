package net.mcreator.modilx.procedures;

import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.network.ModIlxModVariables;

public class SlaproyalePlayerLeavesDimensionProcedure {
	public static void execute(LevelAccessor world) {
		ModIlxModVariables.WorldVariables.get(world).entititiesalive = 0;
		ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
		if (world instanceof ServerLevel _serverLevel)
			_serverLevel.getGameRules().set(GameRules.SPAWN_MOBS, true, world.getServer());
	}
}