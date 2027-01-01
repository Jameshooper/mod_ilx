package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class AaaaaaaaaaaaaaaaOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() < 0.02) {
			if (Math.random() < 0.02) {
				world.setBlock(BlockPos.containing(x + 1, y, z), ModIlxModBlocks.BLOODBRICKS.get().defaultBlockState(), 3);
			} else if (Math.random() < 0.2) {
				world.setBlock(BlockPos.containing(x + 1, y, z), ModIlxModBlocks.SAULIBLOCK.get().defaultBlockState(), 3);
			} else if (Math.random() < 0.4) {
				world.setBlock(BlockPos.containing(x + 1, y, z), ModIlxModBlocks.OUTOWOOD_WOOD.get().defaultBlockState(), 3);
			} else if (Math.random() < 0.7) {
				world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.RED_MUSHROOM_BLOCK.defaultBlockState(), 3);
			} else {
				world.setBlock(BlockPos.containing(x + 1, y, z), Blocks.COAL_BLOCK.defaultBlockState(), 3);
			}
		}
	}
}