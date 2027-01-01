package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Blocks;

import net.mcreator.modilx.block.SauliblockBlock;
import net.mcreator.modilx.block.OutowoodWoodBlock;
import net.mcreator.modilx.block.BloodbricksBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class AaaaaaaaaaaaaaaaOnEntityTickUpdateProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure AaaaaaaaaaaaaaaaOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure AaaaaaaaaaaaaaaaOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure AaaaaaaaaaaaaaaaOnEntityTickUpdate!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure AaaaaaaaaaaaaaaaOnEntityTickUpdate!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if (Math.random() < 0.02) {
			if (Math.random() < 0.02) {
				world.setBlockState(new BlockPos(x + 1, y, z), BloodbricksBlock.block.getDefaultState(), 3);
			} else if (Math.random() < 0.2) {
				world.setBlockState(new BlockPos(x + 1, y, z), SauliblockBlock.block.getDefaultState(), 3);
			} else if (Math.random() < 0.4) {
				world.setBlockState(new BlockPos(x + 1, y, z), OutowoodWoodBlock.block.getDefaultState(), 3);
			} else if (Math.random() < 0.7) {
				world.setBlockState(new BlockPos(x + 1, y, z), Blocks.RED_MUSHROOM_BLOCK.getDefaultState(), 3);
			} else {
				world.setBlockState(new BlockPos(x + 1, y, z), Blocks.COAL_BLOCK.getDefaultState(), 3);
			}
		}
	}
}
