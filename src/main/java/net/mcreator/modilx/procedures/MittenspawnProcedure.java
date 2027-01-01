package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.modilx.network.ModIlxModVariables;

public class MittenspawnProcedure {
	public static boolean execute(LevelAccessor world) {
		return ModIlxModVariables.WorldVariables.get(world).joul;
	}
}