package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;

public class MittenentityOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (!ModIlxModVariables.WorldVariables.get(world).joul) {
			if (!entity.level().isClientSide())
				entity.discard();
		}
	}
}