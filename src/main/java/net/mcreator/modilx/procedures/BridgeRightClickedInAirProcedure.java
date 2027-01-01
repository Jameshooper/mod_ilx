package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.item.BlockItem;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.block.FlowingFluidBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.BlockState;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class BridgeRightClickedInAirProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure BridgeRightClickedInAir!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure BridgeRightClickedInAir!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure BridgeRightClickedInAir!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure BridgeRightClickedInAir!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure BridgeRightClickedInAir!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		if (world.isAirBlock(new BlockPos(x, y - 1, z)) || (world.getBlockState(new BlockPos(x, y - 1, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 1, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 2, z)) || (world.getBlockState(new BlockPos(x, y - 2, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 2, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 3, z)) || (world.getBlockState(new BlockPos(x, y - 3, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 3, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 4, z)) || (world.getBlockState(new BlockPos(x, y - 4, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 4, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 5, z)) || (world.getBlockState(new BlockPos(x, y - 5, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 5, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 6, z)) || (world.getBlockState(new BlockPos(x, y - 6, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 6, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 7, z)) || (world.getBlockState(new BlockPos(x, y - 7, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 7, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 8, z)) || (world.getBlockState(new BlockPos(x, y - 8, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 8, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 9, z)) || (world.getBlockState(new BlockPos(x, y - 9, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 9, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
		if (world.isAirBlock(new BlockPos(x, y - 10, z))
				|| (world.getBlockState(new BlockPos(x, y - 10, z))).getBlock() instanceof FlowingFluidBlock) {
			world.setBlockState(new BlockPos(x, y - 10, z), (new Object() {
				public BlockState toBlock(ItemStack _stk) {
					if (_stk.getItem() instanceof BlockItem) {
						return ((BlockItem) _stk.getItem()).getBlock().getDefaultState();
					}
					return Blocks.AIR.getDefaultState();
				}
			}.toBlock(((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemOffhand() : ItemStack.EMPTY))), 3);
		}
	}
}
