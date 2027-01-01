package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class TimitntRedstoneOnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		ModIlxMod.queueServerWork(10, () -> {
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
			ModIlxMod.queueServerWork(10, () -> {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.TIMITNT.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(10, () -> {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
					ModIlxMod.queueServerWork(10, () -> {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.TIMITNT.get().defaultBlockState(), 3);
						ModIlxMod.queueServerWork(10, () -> {
							world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
							ModIlxMod.queueServerWork(10, () -> {
								world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.TIMITNT.get().defaultBlockState(), 3);
								ModIlxMod.queueServerWork(10, () -> {
									world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
									if (world instanceof ServerLevel _level) {
										LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
										entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(x, y, z)));
										entityToSpawn.setVisualOnly(true);
										_level.addFreshEntity(entityToSpawn);
									}
									ModIlxMod.queueServerWork(1, () -> {
										for (int _i1 = 0; _i1 < 30; _i1++) {
											if (world instanceof ServerLevel _level) {
												Entity entityToSpawn = ModIlxModEntities.TIMI.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
												if (entityToSpawn != null) {
													entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
												}
											}
										}
									});
								});
							});
						});
					});
				});
			});
		});
	}
}