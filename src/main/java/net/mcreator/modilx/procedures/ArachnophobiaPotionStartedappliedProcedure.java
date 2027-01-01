package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.ModIlxMod;

public class ArachnophobiaPotionStartedappliedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		ModIlxMod.queueServerWork(60, () -> {
			for (int _i1 = 0; _i1 < 5; _i1++) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = EntityTypes.SPIDER.spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
					}
				}
			}
		});
		ModIlxMod.queueServerWork(120, () -> {
			for (int _i1 = 0; _i1 < 5; _i1++) {
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = EntityTypes.CAVE_SPIDER.spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
						entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
					}
				}
			}
		});
	}
}