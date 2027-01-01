package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class CcblockBlockDestroyedByPlayerProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() < 0.2) {
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.REDAILII.get().defaultBlockState(), 3);
		} else if (Math.random() < 0.4) {
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.VYMYLY.get().defaultBlockState(), 3);
		} else if (Math.random() < 0.6) {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.SMOOTH_QUARTZ_STAIRS.defaultBlockState(), 3);
		} else if (Math.random() < 0.8) {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.GRANITE.defaultBlockState(), 3);
		} else {
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, x, y, z, 4, Level.ExplosionInteraction.TNT);
		}
	}
}