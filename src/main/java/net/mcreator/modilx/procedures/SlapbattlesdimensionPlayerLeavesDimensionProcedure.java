package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.modilx.network.ModIlxModVariables;

public class SlapbattlesdimensionPlayerLeavesDimensionProcedure {
	public static void execute(LevelAccessor world) {
		ModIlxModVariables.WorldVariables.get(world).joul = false;
		ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
	}
}