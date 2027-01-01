package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class RaakyblockNeighbourBlockChangesProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.CATLIQUID.get().defaultBlockState(), 3);
		} else if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x + 1, y, z), ModIlxModBlocks.CATLIQUID.get().defaultBlockState(), 3);
		} else if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x - 1, y, z), ModIlxModBlocks.CATLIQUID.get().defaultBlockState(), 3);
		} else if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y, z + 1), ModIlxModBlocks.CATLIQUID.get().defaultBlockState(), 3);
		} else if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y, z - 1), ModIlxModBlocks.CATLIQUID.get().defaultBlockState(), 3);
		}
	}
}