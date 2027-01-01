package net.mcreator.modilx.procedures;

import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;

public class KeepingPotionExpiresProcedure {
	public static void execute(LevelAccessor world) {
		if (world instanceof ServerLevel _serverLevel)
			_serverLevel.getGameRules().set(GameRules.KEEP_INVENTORY, false, world.getServer());
	}
}