package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.init.ModIlxModGameRules;

public class GameruuulProcedure {
	public static boolean execute(LevelAccessor world) {
		if (world instanceof ServerLevel _serverLevel)
			_serverLevel.getGameRules().set(ModIlxModGameRules.CANSTEALKILLS.get(), (!(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get()))), world.getServer());
		return world instanceof ServerLevel _serverLevelGR2 && _serverLevelGR2.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get());
	}
}