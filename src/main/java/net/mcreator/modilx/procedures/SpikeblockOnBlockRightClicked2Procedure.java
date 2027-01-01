package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class SpikeblockOnBlockRightClicked2Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.setBlock(BlockPos.containing(x, y + 1, z), ModIlxModBlocks.PIIKI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.SPLOKPIIKION.get().defaultBlockState(), 3);
	}
}