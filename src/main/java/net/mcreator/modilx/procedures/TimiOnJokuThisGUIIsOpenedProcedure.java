package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.modilx.network.ModIlxModVariables;

public class TimiOnJokuThisGUIIsOpenedProcedure {
	public static void execute(LevelAccessor world) {
		ModIlxModVariables.WorldVariables.get(world).timinuicount = Math.round(Math.random() * 5) + 10;
		ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
	}
}