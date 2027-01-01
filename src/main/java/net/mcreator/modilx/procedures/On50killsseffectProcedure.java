package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModGameRules;

public class On50killsseffectProcedure {
	public static boolean execute(LevelAccessor world) {
		return ModIlxModVariables.WorldVariables.get(world).on50kills && !(world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(ModIlxModGameRules.DISABLE_50KILLS_SCREEN.get()));
	}
}