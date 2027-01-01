package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.FlowingFluidBlock;
import net.minecraft.block.Blocks;

import net.mcreator.modilx.block.Cakeblock5rareBlock;
import net.mcreator.modilx.block.Cakeblock4Block;
import net.mcreator.modilx.block.Cakeblock3Block;
import net.mcreator.modilx.block.Cakeblock2Block;
import net.mcreator.modilx.block.Cakeblock1Block;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class MAKEITCAKERightClickedOnBlockProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure MAKEITCAKERightClickedOnBlock!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure MAKEITCAKERightClickedOnBlock!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure MAKEITCAKERightClickedOnBlock!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure MAKEITCAKERightClickedOnBlock!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		double random_cake = 0;
		random_cake = Math.round(Math.random() * 4);
		if (!((world.getBlockState(new BlockPos(x, y, z))).getBlock() == Blocks.AIR)
				|| !((world.getBlockState(new BlockPos(x, y, z))).getBlock() == Blocks.VOID_AIR)
				|| !((world.getBlockState(new BlockPos(x, y, z))).getBlock() == Blocks.CAVE_AIR)
				|| !((world.getBlockState(new BlockPos(x, y, z))).getBlock() == Blocks.BEDROCK)) {
			if (!((world.getBlockState(new BlockPos(x, y, z))).getBlock() instanceof FlowingFluidBlock)) {
				if (random_cake == 0) {
					world.setBlockState(new BlockPos(x, y, z), Cakeblock1Block.block.getDefaultState(), 3);
				} else if (random_cake == 1) {
					world.setBlockState(new BlockPos(x, y, z), Cakeblock2Block.block.getDefaultState(), 3);
				} else if (random_cake == 2) {
					world.setBlockState(new BlockPos(x, y, z), Cakeblock3Block.block.getDefaultState(), 3);
				} else if (random_cake == 3) {
					world.setBlockState(new BlockPos(x, y, z), Cakeblock4Block.block.getDefaultState(), 3);
				} else {
					world.setBlockState(new BlockPos(x, y, z), Cakeblock5rareBlock.block.getDefaultState(), 3);
				}
			}
		}
	}
}
