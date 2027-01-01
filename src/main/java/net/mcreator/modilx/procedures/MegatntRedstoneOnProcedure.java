package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class MegatntRedstoneOnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		ModIlxMod.queueServerWork(5, () -> {
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
			ModIlxMod.queueServerWork(5, () -> {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(5, () -> {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
					ModIlxMod.queueServerWork(5, () -> {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
						ModIlxMod.queueServerWork(5, () -> {
							world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
							ModIlxMod.queueServerWork(5, () -> {
								world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
								ModIlxMod.queueServerWork(5, () -> {
									world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
									ModIlxMod.queueServerWork(5, () -> {
										world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.MEGATNT.get().defaultBlockState(), 3);
										ModIlxMod.queueServerWork(5, () -> {
											world.setBlock(BlockPos.containing(x, y, z), Blocks.CAVE_AIR.defaultBlockState(), 3);
										});
										ModIlxMod.queueServerWork(1, () -> {
											for (int _i1 = 0; _i1 < 5; _i1++) {
												ModIlxMod.queueServerWork(10, () -> {
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x + Math.random() * 10), y, z, 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x + Math.random() * 10), y, z, 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x + Math.random() * 10), y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x + Math.random() * 10), y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x - Math.random() * 10), y, z, 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x - Math.random() * 10), y, z, 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x - Math.random() * 10), y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x - Math.random() * 10), y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
												});
												ModIlxMod.queueServerWork(10, () -> {
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x + Math.random() * 10), (y - Math.random() * 10), z, 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x + Math.random() * 10), (y - Math.random() * 10), z, 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, y, (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x + Math.random() * 10), (y - Math.random() * 10), (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x + Math.random() * 10), (y - Math.random() * 10), (z + Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x - Math.random() * 10), (y - Math.random() * 10), z, 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x - Math.random() * 10), (y - Math.random() * 10), z, 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, y, (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x - Math.random() * 10), (y - Math.random() * 10), (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, (x - Math.random() * 10), (y - Math.random() * 10), (z - Math.random() * 10), 30, Level.ExplosionInteraction.TNT);
												});
											}
											ModIlxMod.queueServerWork(50, () -> {
												for (int _i1 = 0; _i1 < 5; _i1++) {
													ModIlxMod.queueServerWork(10, () -> {
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, (x + Math.random() * 100), y, z, 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, x, y, (z + Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, (x + Math.random() * 100), y, z, 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, x, y, (z + Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, (x + Math.random() * 100), y, (z + Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, (x + Math.random() * 100), y, (z + Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, (x - Math.random() * 100), y, z, 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, x, y, (z - Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, (x - Math.random() * 100), y, z, 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, x, y, (z - Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, (x - Math.random() * 100), y, (z - Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, (x - Math.random() * 100), y, (z - Math.random() * 100), 30, Level.ExplosionInteraction.TNT);
													});
												}
											});
										});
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