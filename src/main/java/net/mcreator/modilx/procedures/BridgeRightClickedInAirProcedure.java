package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

public class BridgeRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.isEmptyBlock(BlockPos.containing(x, y - 1, z)) || (world.getBlockState(BlockPos.containing(x, y - 1, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 1, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 2, z)) || (world.getBlockState(BlockPos.containing(x, y - 2, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 2, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 3, z)) || (world.getBlockState(BlockPos.containing(x, y - 3, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 3, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 4, z)) || (world.getBlockState(BlockPos.containing(x, y - 4, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 4, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 5, z)) || (world.getBlockState(BlockPos.containing(x, y - 5, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 5, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 6, z)) || (world.getBlockState(BlockPos.containing(x, y - 6, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 6, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 7, z)) || (world.getBlockState(BlockPos.containing(x, y - 7, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 7, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 8, z)) || (world.getBlockState(BlockPos.containing(x, y - 8, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 8, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 9, z)) || (world.getBlockState(BlockPos.containing(x, y - 9, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 9, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
		if (world.isEmptyBlock(BlockPos.containing(x, y - 10, z)) || (world.getBlockState(BlockPos.containing(x, y - 10, z))).getBlock() instanceof LiquidBlock) {
			world.setBlock(BlockPos.containing(x, y - 10, z),
					((entity instanceof LivingEntity _livEnt ? _livEnt.getOffhandItem() : ItemStack.EMPTY).getItem() instanceof BlockItem _bi ? _bi.getBlock().defaultBlockState() : Blocks.AIR.defaultBlockState()), 3);
		}
	}
}