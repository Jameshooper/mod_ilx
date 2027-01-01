package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModEntities;

public class FeikkisolartomatomuussiUpdateTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() < 0.01) {
			if (Math.random() < 0.25) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.MUURKANUT.get().spawn(_level, BlockPos.containing(x + Math.random() * 5, y, z + Math.random() * 5), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
					}
				}
			} else if (Math.random() < 0.5) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.MUURKANUT.get().spawn(_level, BlockPos.containing(x - Math.random() * 5, y, z + Math.random() * 5), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
					}
				}
			} else if (Math.random() < 0.75) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.MUURKANUT.get().spawn(_level, BlockPos.containing(x + Math.random() * 5, y, z - Math.random() * 5), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
					}
				}
			} else {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.MUURKANUT.get().spawn(_level, BlockPos.containing(x - Math.random() * 5, y, z - Math.random() * 5), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
					}
				}
			}
		}
	}
}