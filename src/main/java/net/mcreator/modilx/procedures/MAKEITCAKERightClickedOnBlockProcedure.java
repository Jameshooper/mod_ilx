package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class MAKEITCAKERightClickedOnBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		double random_cake = 0;
		random_cake = Math.round(Math.random() * 4);
		if (!((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.AIR) || !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.VOID_AIR)
				|| !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.CAVE_AIR) || !((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == Blocks.BEDROCK)) {
			if (!((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() instanceof LiquidBlock)) {
				if (random_cake == 0) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.CAKEBLOCK_1.get().defaultBlockState(), 3);
				} else if (random_cake == 1) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.CAKEBLOCK_2.get().defaultBlockState(), 3);
				} else if (random_cake == 2) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.CAKEBLOCK_3.get().defaultBlockState(), 3);
				} else if (random_cake == 3) {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.CAKEBLOCK_4.get().defaultBlockState(), 3);
				} else {
					world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.CAKEBLOCK_5RARE.get().defaultBlockState(), 3);
				}
			}
		}
	}
}