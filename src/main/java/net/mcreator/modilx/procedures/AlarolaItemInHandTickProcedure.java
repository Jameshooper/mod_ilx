package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;

import net.mcreator.modilx.block.AlariikiBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class AlarolaItemInHandTickProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure AlarolaItemInHandTick!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure AlarolaItemInHandTick!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure AlarolaItemInHandTick!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure AlarolaItemInHandTick!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if (world.isAirBlock(new BlockPos(x, y - 1, z))) {
			world.setBlockState(new BlockPos(x, y - 1, z), AlariikiBlock.block.getDefaultState(), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 1, z - 1))) {
			world.setBlockState(new BlockPos(x, y - 1, z - 1), AlariikiBlock.block.getDefaultState(), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 1, z + 1))) {
			world.setBlockState(new BlockPos(x, y - 1, z + 1), AlariikiBlock.block.getDefaultState(), 3);
		}
		if (world.isAirBlock(new BlockPos(x + 1, y - 1, z - 1))) {
			world.setBlockState(new BlockPos(x + 1, y - 1, z - 1), AlariikiBlock.block.getDefaultState(), 3);
		}
		if (world.isAirBlock(new BlockPos(x + 1, y - 1, z + 1))) {
			world.setBlockState(new BlockPos(x + 1, y - 1, z + 1), AlariikiBlock.block.getDefaultState(), 3);
		}
		if (world.isAirBlock(new BlockPos(x + 1, y - 1, z))) {
			world.setBlockState(new BlockPos(x + 1, y - 1, z), AlariikiBlock.block.getDefaultState(), 3);
		}
		if (world.isAirBlock(new BlockPos(x - 1, y - 1, z - 1))) {
			world.setBlockState(new BlockPos(x - 1, y - 1, z - 1), AlariikiBlock.block.getDefaultState(), 3);
		}
		if (world.isAirBlock(new BlockPos(x - 1, y - 1, z + 1))) {
			world.setBlockState(new BlockPos(x - 1, y - 1, z + 1), AlariikiBlock.block.getDefaultState(), 3);
		}
		if (world.isAirBlock(new BlockPos(x - 1, y - 1, z))) {
			world.setBlockState(new BlockPos(x - 1, y - 1, z), AlariikiBlock.block.getDefaultState(), 3);
		}
	}
}
