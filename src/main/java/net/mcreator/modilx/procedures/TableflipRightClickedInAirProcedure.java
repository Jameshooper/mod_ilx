package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModEntities;

public class TableflipRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof ServerLevel _level) {
			Entity entityToSpawn = ModIlxModEntities.TAPLE.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
			if (entityToSpawn != null) {
				entityToSpawn.setYRot(1);
				entityToSpawn.setYBodyRot(1);
				entityToSpawn.setYHeadRot(1);
				entityToSpawn.setXRot(1);
				entityToSpawn.setDeltaMovement((Math.random() * 10 - 5), 0.3, (Math.random() * 10 - 5));
			}
		}
	}
}