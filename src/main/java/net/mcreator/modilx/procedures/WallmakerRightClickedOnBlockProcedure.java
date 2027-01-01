package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;

import net.mcreator.modilx.block.RaaheliBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class WallmakerRightClickedOnBlockProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure WallmakerRightClickedOnBlock!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure WallmakerRightClickedOnBlock!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure WallmakerRightClickedOnBlock!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure WallmakerRightClickedOnBlock!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		world.setBlockState(new BlockPos(x, y, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 1, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 2, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 3, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 4, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 5, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 6, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 7, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 8, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 9, z), RaaheliBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(x, y + 10, z), RaaheliBlock.block.getDefaultState(), 3);
	}
}
