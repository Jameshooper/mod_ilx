package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class Placer1cRightClickedOnBlockProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		world.setBlock(BlockPos.containing(entity.getX(), entity.getY() - 1, entity.getZ()), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() - 1, entity.getY() - 1, entity.getZ()), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() + 1, entity.getY() - 1, entity.getZ()), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() + 1, entity.getY() - 1, entity.getZ() + 1), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() - 1, entity.getY() - 1, entity.getZ() + 1), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() + 1, entity.getY() - 1, entity.getZ() - 1), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX() - 1, entity.getY() - 1, entity.getZ() - 1), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX(), entity.getY() - 1, entity.getZ() - 1), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
		world.setBlock(BlockPos.containing(entity.getX(), entity.getY() - 1, entity.getZ() + 1), ModIlxModBlocks.ASVALTTI.get().defaultBlockState(), 3);
	}
}