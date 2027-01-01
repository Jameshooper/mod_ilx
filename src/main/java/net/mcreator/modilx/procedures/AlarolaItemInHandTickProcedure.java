package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class AlarolaItemInHandTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world.isEmptyBlock(BlockPos.containing(x, y - 1, z))) {
			world.setBlock(BlockPos.containing(x, y - 1, z), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 1, z - 1))) {
			world.setBlock(BlockPos.containing(x, y - 1, z - 1), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 1, z + 1))) {
			world.setBlock(BlockPos.containing(x, y - 1, z + 1), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x + 1, y - 1, z - 1))) {
			world.setBlock(BlockPos.containing(x + 1, y - 1, z - 1), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x + 1, y - 1, z + 1))) {
			world.setBlock(BlockPos.containing(x + 1, y - 1, z + 1), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x + 1, y - 1, z))) {
			world.setBlock(BlockPos.containing(x + 1, y - 1, z), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x - 1, y - 1, z - 1))) {
			world.setBlock(BlockPos.containing(x - 1, y - 1, z - 1), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x - 1, y - 1, z + 1))) {
			world.setBlock(BlockPos.containing(x - 1, y - 1, z + 1), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x - 1, y - 1, z))) {
			world.setBlock(BlockPos.containing(x - 1, y - 1, z), ModIlxModBlocks.ALARIIKI.get().defaultBlockState(), 3);
		}
	}
}