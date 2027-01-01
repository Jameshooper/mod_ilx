package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class AlariikiBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		ModIlxMod.queueServerWork(2000, () -> {
			if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModIlxModBlocks.ALARIIKI.get()) {
				world.setBlock(BlockPos.containing(x, y, z), Blocks.CAVE_AIR.defaultBlockState(), 3);
			}
		});
	}
}