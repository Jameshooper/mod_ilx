package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class IcetntRedstoneOnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		for (int _i1 = 0; _i1 < 5; _i1++) {
			ModIlxMod.queueServerWork(20, () -> {
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(20, () -> {
					world.setBlock(BlockPos.containing(x, y, z), Blocks.PACKED_ICE.defaultBlockState(), 3);
				});
			});
		}
		ModIlxMod.queueServerWork(200, () -> {
			if (!(world.isEmptyBlock(BlockPos.containing(x, 1 - y, z)) && (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x, y - 1, z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x, 1 - y, 1 - z)) && (world.getBlockState(BlockPos.containing(x, y - 1, 1 - z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x, y - 1, 1 - z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x, 1 + y, z)) && (world.getBlockState(BlockPos.containing(x, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x, y + 1, z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x, 1 + y, 1 - z)) && (world.getBlockState(BlockPos.containing(x, y + 1, 1 - z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x, y + 1, 1 - z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x, 1 - y, 1 + z)) && (world.getBlockState(BlockPos.containing(x, y - 1, 1 + z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x, y - 1, 1 + z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x - 1, 1 - y, z)) && (world.getBlockState(BlockPos.containing(x - 1, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x - 1, y - 1, z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x - 1, 1 - y, 1 - z)) && (world.getBlockState(BlockPos.containing(x - 1, y - 1, 1 - z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x - 1, y - 1, 1 - z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x - 1, 1 + y, z)) && (world.getBlockState(BlockPos.containing(x - 1, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x - 1, y + 1, z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x - 1, 1 + y, 1 - z)) && (world.getBlockState(BlockPos.containing(x - 1, y + 1, 1 - z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x - 1, y + 1, 1 - z), Blocks.ICE.defaultBlockState(), 3);
			}
			if (!(world.isEmptyBlock(BlockPos.containing(x - 1, 1 - y, 1 + z)) && (world.getBlockState(BlockPos.containing(x - 1, y - 1, 1 + z))).getBlock() == Blocks.BEDROCK)) {
				world.setBlock(BlockPos.containing(x - 1, y - 1, 1 + z), Blocks.ICE.defaultBlockState(), 3);
			}
		});
	}
}