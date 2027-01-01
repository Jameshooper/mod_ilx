package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.ModIlxMod;

public class BlockstickRightClickedOnBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world.isEmptyBlock(BlockPos.containing(x, y, z))) {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.CONCRETE.red().defaultBlockState(), 3);
		}
		ModIlxMod.queueServerWork(3, () -> {
			if (world.isEmptyBlock(BlockPos.containing(x, y + 1, z))) {
				world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.CONCRETE.orange().defaultBlockState(), 3);
			}
			ModIlxMod.queueServerWork(3, () -> {
				if (world.isEmptyBlock(BlockPos.containing(x, y + 2, z))) {
					world.setBlock(BlockPos.containing(x, y + 2, z), Blocks.CONCRETE.yellow().defaultBlockState(), 3);
				}
				ModIlxMod.queueServerWork(3, () -> {
					if (world.isEmptyBlock(BlockPos.containing(x, y + 3, z))) {
						world.setBlock(BlockPos.containing(x, y + 3, z), Blocks.CONCRETE.lime().defaultBlockState(), 3);
					}
					ModIlxMod.queueServerWork(3, () -> {
						if (world.isEmptyBlock(BlockPos.containing(x, y + 4, z))) {
							world.setBlock(BlockPos.containing(x, y + 4, z), Blocks.CONCRETE.green().defaultBlockState(), 3);
						}
						ModIlxMod.queueServerWork(3, () -> {
							if (world.isEmptyBlock(BlockPos.containing(x, y + 5, z))) {
								world.setBlock(BlockPos.containing(x, y + 5, z), Blocks.CONCRETE_POWDER.cyan().defaultBlockState(), 3);
							}
							ModIlxMod.queueServerWork(3, () -> {
								if (world.isEmptyBlock(BlockPos.containing(x, y + 6, z))) {
									world.setBlock(BlockPos.containing(x, y + 6, z), Blocks.CONCRETE.lightBlue().defaultBlockState(), 3);
								}
								ModIlxMod.queueServerWork(3, () -> {
									if (world.isEmptyBlock(BlockPos.containing(x, y + 7, z))) {
										world.setBlock(BlockPos.containing(x, y + 7, z), Blocks.CONCRETE.blue().defaultBlockState(), 3);
									}
									ModIlxMod.queueServerWork(3, () -> {
										if (world.isEmptyBlock(BlockPos.containing(x, y + 8, z))) {
											world.setBlock(BlockPos.containing(x, y + 8, z), Blocks.CONCRETE.purple().defaultBlockState(), 3);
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