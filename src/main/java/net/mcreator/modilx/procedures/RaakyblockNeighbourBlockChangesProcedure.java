package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.FlowingFluidBlock;

import net.mcreator.modilx.block.CatliquidBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class RaakyblockNeighbourBlockChangesProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure RaakyblockNeighbourBlockChanges!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure RaakyblockNeighbourBlockChanges!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure RaakyblockNeighbourBlockChanges!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure RaakyblockNeighbourBlockChanges!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if ((world.getBlockState(new BlockPos(x, y, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y, z), CatliquidBlock.block.getDefaultState(), 3);
		} else if ((world.getBlockState(new BlockPos(x + 1, y, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x + 1, y, z), CatliquidBlock.block.getDefaultState(), 3);
		} else if ((world.getBlockState(new BlockPos(x - 1, y, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x - 1, y, z), CatliquidBlock.block.getDefaultState(), 3);
		} else if ((world.getBlockState(new BlockPos(x, y, z + 1))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y, z + 1), CatliquidBlock.block.getDefaultState(), 3);
		} else if ((world.getBlockState(new BlockPos(x, y, z - 1))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y, z - 1), CatliquidBlock.block.getDefaultState(), 3);
		}
	}
}
