package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.init.ModIlxModGameRules;

public class KuulapaivaPotionExpiresProcedure {
	public static void execute(LevelAccessor world) {
		if (world instanceof ServerLevel _serverLevel)
			_serverLevel.getGameRules().set(ModIlxModGameRules.KUULAPAIVANEW.get(), false, world.getServer());
	}
}