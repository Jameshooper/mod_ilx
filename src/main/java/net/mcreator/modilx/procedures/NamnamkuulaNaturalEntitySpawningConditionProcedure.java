package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.init.ModIlxModGameRules;

public class NamnamkuulaNaturalEntitySpawningConditionProcedure {
	public static boolean execute(LevelAccessor world) {
		return world instanceof ServerLevel _serverLevelGR0 && _serverLevelGR0.getGameRules().get(ModIlxModGameRules.KUULAPAIVANEW.get());
	}
}