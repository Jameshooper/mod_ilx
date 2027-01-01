package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class CrazyyyyyyyProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		boolean found = false;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		ModIlxMod.queueServerWork(4, () -> {
			if (world.isEmptyBlock(BlockPos.containing(x, y - 1, z))) {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.YYLI.get().defaultBlockState(), 3);
				world.setBlock(BlockPos.containing(x, y - 1, z), ModIlxModBlocks.RANDOCRAZY.get().defaultBlockState(), 3);
			} else {
				if (world.isEmptyBlock(BlockPos.containing(x, y - 1, z)) && Math.random() < 0.166) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.YYLI.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y - 1, z), ModIlxModBlocks.RANDOCRAZY.get().defaultBlockState(), 3);
				} else if (world.isEmptyBlock(BlockPos.containing(x, y + 1, z)) && Math.random() < 0.332) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.YYLI.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y + 1, z), ModIlxModBlocks.RANDOCRAZY.get().defaultBlockState(), 3);
				} else if (world.isEmptyBlock(BlockPos.containing(x, y, z + 1)) && Math.random() < 0.498) {
					if (Math.random() < 0.1) {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.ERROR.get().defaultBlockState(), 3);
					} else {
						world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.YYLI.get().defaultBlockState(), 3);
					}
					world.setBlock(BlockPos.containing(x, y, z + 1), ModIlxModBlocks.RANDOCRAZY.get().defaultBlockState(), 3);
				} else if (world.isEmptyBlock(BlockPos.containing(x, y, z - 1)) && Math.random() < 0.664) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.YYLI.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x, y, z - 1), ModIlxModBlocks.RANDOCRAZY.get().defaultBlockState(), 3);
				} else if (world.isEmptyBlock(BlockPos.containing(x - 1, y, z)) && Math.random() < 0.83) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.YYLI.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x - 1, y, z), ModIlxModBlocks.RANDOCRAZY.get().defaultBlockState(), 3);
				} else if (world.isEmptyBlock(BlockPos.containing(x + 1, y, z)) && Math.random() < 0.83) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.YYLI.get().defaultBlockState(), 3);
					world.setBlock(BlockPos.containing(x + 1, y, z), ModIlxModBlocks.RANDOCRAZY.get().defaultBlockState(), 3);
				} else {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.RANDOCRAZY.get().defaultBlockState(), 3);
				}
			}
		});
	}
}