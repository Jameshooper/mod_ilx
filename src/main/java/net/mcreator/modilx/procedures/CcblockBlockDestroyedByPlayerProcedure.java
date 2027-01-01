package net.mcreator.modilx.procedures;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Blocks;

import net.mcreator.modilx.block.VymylyBlock;
import net.mcreator.modilx.block.RedailiiBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class CcblockBlockDestroyedByPlayerProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure CcblockBlockDestroyedByPlayer!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure CcblockBlockDestroyedByPlayer!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure CcblockBlockDestroyedByPlayer!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure CcblockBlockDestroyedByPlayer!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		if (Math.random() < 0.2) {
			world.setBlockState(new BlockPos(x, y, z), RedailiiBlock.block.getDefaultState(), 3);
		} else if (Math.random() < 0.4) {
			world.setBlockState(new BlockPos(x, y, z), VymylyBlock.block.getDefaultState(), 3);
		} else if (Math.random() < 0.6) {
			world.setBlockState(new BlockPos(x, y, z), Blocks.SMOOTH_QUARTZ_STAIRS.getDefaultState(), 3);
		} else if (Math.random() < 0.8) {
			world.setBlockState(new BlockPos(x, y, z), Blocks.GRANITE.getDefaultState(), 3);
		} else {
			if (world instanceof World && !((World) world).isRemote) {
				((World) world).createExplosion(null, (int) x, (int) y, (int) z, (float) 4, Explosion.Mode.BREAK);
			}
		}
	}
}
