package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.block.AsvalttiBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class Placer1cRightClickedOnBlockProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Placer1cRightClickedOnBlock!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Placer1cRightClickedOnBlock!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		Entity entity = (Entity) dependencies.get("entity");
		world.setBlockState(new BlockPos(entity.getPosX(), entity.getPosY() - 1, entity.getPosZ()), AsvalttiBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(entity.getPosX() - 1, entity.getPosY() - 1, entity.getPosZ()), AsvalttiBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(entity.getPosX() + 1, entity.getPosY() - 1, entity.getPosZ()), AsvalttiBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(entity.getPosX() + 1, entity.getPosY() - 1, entity.getPosZ() + 1), AsvalttiBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(entity.getPosX() - 1, entity.getPosY() - 1, entity.getPosZ() + 1), AsvalttiBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(entity.getPosX() + 1, entity.getPosY() - 1, entity.getPosZ() - 1), AsvalttiBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(entity.getPosX() - 1, entity.getPosY() - 1, entity.getPosZ() - 1), AsvalttiBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(entity.getPosX(), entity.getPosY() - 1, entity.getPosZ() - 1), AsvalttiBlock.block.getDefaultState(), 3);
		world.setBlockState(new BlockPos(entity.getPosX(), entity.getPosY() - 1, entity.getPosZ() + 1), AsvalttiBlock.block.getDefaultState(), 3);
	}
}
