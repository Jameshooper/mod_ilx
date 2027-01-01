package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class WallmakerRightClickedOnBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 1, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 2, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 3, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 4, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 5, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 6, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 7, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 8, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 9, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y + 10, z), ModIlxModBlocks.RAAHELI.get().defaultBlockState(), 3);
	}
}