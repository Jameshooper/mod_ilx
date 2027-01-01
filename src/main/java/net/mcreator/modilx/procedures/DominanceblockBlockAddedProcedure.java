package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.ModIlxMod;

public class DominanceblockBlockAddedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		ModIlxMod.queueServerWork(400, () -> {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
		});
	}
}