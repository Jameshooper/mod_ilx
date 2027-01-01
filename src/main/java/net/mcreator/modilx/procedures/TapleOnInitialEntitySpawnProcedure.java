package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

public class TapleOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		ModIlxMod.queueServerWork(1200, () -> {
			if (!entity.level().isClientSide())
				entity.discard();
		});
	}
}