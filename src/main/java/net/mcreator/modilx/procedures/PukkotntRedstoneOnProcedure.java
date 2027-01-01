package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class PukkotntRedstoneOnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
		ModIlxMod.queueServerWork(5, () -> {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
			ModIlxMod.queueServerWork(5, () -> {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(5, () -> {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
					ModIlxMod.queueServerWork(5, () -> {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
						ModIlxMod.queueServerWork(5, () -> {
							world.setBlock(BlockPos.containing(x, y, z), Blocks.REDSTONE_BLOCK.defaultBlockState(), 3);
							ModIlxMod.queueServerWork(5, () -> {
								world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
								ModIlxMod.queueServerWork(5, () -> {
									world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
									if (world instanceof Level _level && !_level.isClientSide())
										_level.explode(null, x, y, z, 80, Level.ExplosionInteraction.BLOCK);
									ModIlxMod.queueServerWork(4, () -> {
										if (world instanceof Level _level && !_level.isClientSide())
											_level.explode(null, x, (y - 5), z, 70, Level.ExplosionInteraction.BLOCK);
										if (world instanceof Level _level && !_level.isClientSide())
											_level.explode(null, x, (y - 10), z, 70, Level.ExplosionInteraction.BLOCK);
										if (world instanceof Level _level && !_level.isClientSide())
											_level.explode(null, x, (y - 15), z, 70, Level.ExplosionInteraction.BLOCK);
										if (world instanceof Level _level && !_level.isClientSide())
											_level.explode(null, x, (y - 20), z, 70, Level.ExplosionInteraction.BLOCK);
										ModIlxMod.queueServerWork(4, () -> {
											if (world instanceof Level _level && !_level.isClientSide())
												_level.explode(null, x, (y - 25), z, 60, Level.ExplosionInteraction.BLOCK);
											if (world instanceof Level _level && !_level.isClientSide())
												_level.explode(null, x, (y - 30), z, 60, Level.ExplosionInteraction.BLOCK);
											if (world instanceof Level _level && !_level.isClientSide())
												_level.explode(null, x, (y - 35), z, 50, Level.ExplosionInteraction.BLOCK);
											if (world instanceof Level _level && !_level.isClientSide())
												_level.explode(null, x, (y - 40), z, 50, Level.ExplosionInteraction.BLOCK);
											ModIlxMod.queueServerWork(4, () -> {
												if (world instanceof Level _level && !_level.isClientSide())
													_level.explode(null, x, (y - 45), z, 40, Level.ExplosionInteraction.BLOCK);
												if (world instanceof Level _level && !_level.isClientSide())
													_level.explode(null, x, (y - 50), z, 40, Level.ExplosionInteraction.BLOCK);
												if (world instanceof Level _level && !_level.isClientSide())
													_level.explode(null, x, (y - 55), z, 30, Level.ExplosionInteraction.BLOCK);
												if (world instanceof Level _level && !_level.isClientSide())
													_level.explode(null, x, (y - 60), z, 30, Level.ExplosionInteraction.BLOCK);
												ModIlxMod.queueServerWork(4, () -> {
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, (y - 64), z, 30, Level.ExplosionInteraction.BLOCK);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, (y - 70), z, 30, Level.ExplosionInteraction.BLOCK);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, (y - 75), z, 20, Level.ExplosionInteraction.BLOCK);
													if (world instanceof Level _level && !_level.isClientSide())
														_level.explode(null, x, (y - 80), z, 20, Level.ExplosionInteraction.BLOCK);
													ModIlxMod.queueServerWork(4, () -> {
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, x, (y - 64), z, 20, Level.ExplosionInteraction.BLOCK);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, x, (y - 70), z, 10, Level.ExplosionInteraction.BLOCK);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, x, (y - 75), z, 10, Level.ExplosionInteraction.BLOCK);
														if (world instanceof Level _level && !_level.isClientSide())
															_level.explode(null, x, (y - 80), z, 8, Level.ExplosionInteraction.BLOCK);
														ModIlxMod.queueServerWork(4, () -> {
															if (world instanceof Level _level && !_level.isClientSide())
																_level.explode(null, x, (y - 90), z, 20, Level.ExplosionInteraction.BLOCK);
															if (world instanceof Level _level && !_level.isClientSide())
																_level.explode(null, x, (y - 95), z, 10, Level.ExplosionInteraction.BLOCK);
															if (world instanceof Level _level && !_level.isClientSide())
																_level.explode(null, x, (y - 100), z, 10, Level.ExplosionInteraction.BLOCK);
															if (world instanceof Level _level && !_level.isClientSide())
																_level.explode(null, x, (y - 105), z, 8, Level.ExplosionInteraction.BLOCK);
															ModIlxMod.queueServerWork(4, () -> {
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, (y - 110), z, 5, Level.ExplosionInteraction.BLOCK);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, (y - 115), z, 3, Level.ExplosionInteraction.BLOCK);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, (y - 120), z, 2, Level.ExplosionInteraction.BLOCK);
																if (world instanceof Level _level && !_level.isClientSide())
																	_level.explode(null, x, (y - 125), z, 1, Level.ExplosionInteraction.BLOCK);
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
					});
				});
			});
		});
	}
}