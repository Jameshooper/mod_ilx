package net.mcreator.modilx.procedures;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;

import net.mcreator.modilx.block.YyliBlock;
import net.mcreator.modilx.block.RandocrazyBlock;
import net.mcreator.modilx.block.ErrorBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class CrazyyyyyyyProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Crazyyyyyyy!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure Crazyyyyyyy!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure Crazyyyyyyy!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure Crazyyyyyyy!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		boolean found = false;
		double sx = 0;
		double sy = 0;
		double sz = 0;
		new Object() {
			private int ticks = 0;
			private float waitTicks;
			private IWorld world;

			public void start(IWorld world, int waitTicks) {
				this.waitTicks = waitTicks;
				MinecraftForge.EVENT_BUS.register(this);
				this.world = world;
			}

			@SubscribeEvent
			public void tick(TickEvent.ServerTickEvent event) {
				if (event.phase == TickEvent.Phase.END) {
					this.ticks += 1;
					if (this.ticks >= this.waitTicks)
						run();
				}
			}

			private void run() {
				if (world.isAirBlock(new BlockPos(x, y - 1, z))) {
					world.setBlockState(new BlockPos(x, y, z), YyliBlock.block.getDefaultState(), 3);
					world.setBlockState(new BlockPos(x, y - 1, z), RandocrazyBlock.block.getDefaultState(), 3);
				} else {
					if (world.isAirBlock(new BlockPos(x, y - 1, z)) && Math.random() < 0.166) {
						world.setBlockState(new BlockPos(x, y, z), YyliBlock.block.getDefaultState(), 3);
						world.setBlockState(new BlockPos(x, y - 1, z), RandocrazyBlock.block.getDefaultState(), 3);
					} else if (world.isAirBlock(new BlockPos(x, y + 1, z)) && Math.random() < 0.332) {
						world.setBlockState(new BlockPos(x, y, z), YyliBlock.block.getDefaultState(), 3);
						world.setBlockState(new BlockPos(x, y + 1, z), RandocrazyBlock.block.getDefaultState(), 3);
					} else if (world.isAirBlock(new BlockPos(x, y, z + 1)) && Math.random() < 0.498) {
						if (Math.random() < 0.1) {
							world.setBlockState(new BlockPos(x, y, z), ErrorBlock.block.getDefaultState(), 3);
						} else {
							world.setBlockState(new BlockPos(x, y, z), YyliBlock.block.getDefaultState(), 3);
						}
						world.setBlockState(new BlockPos(x, y, z + 1), RandocrazyBlock.block.getDefaultState(), 3);
					} else if (world.isAirBlock(new BlockPos(x, y, z - 1)) && Math.random() < 0.664) {
						world.setBlockState(new BlockPos(x, y, z), YyliBlock.block.getDefaultState(), 3);
						world.setBlockState(new BlockPos(x, y, z - 1), RandocrazyBlock.block.getDefaultState(), 3);
					} else if (world.isAirBlock(new BlockPos(x - 1, y, z)) && Math.random() < 0.83) {
						world.setBlockState(new BlockPos(x, y, z), YyliBlock.block.getDefaultState(), 3);
						world.setBlockState(new BlockPos(x - 1, y, z), RandocrazyBlock.block.getDefaultState(), 3);
					} else if (world.isAirBlock(new BlockPos(x + 1, y, z)) && Math.random() < 0.83) {
						world.setBlockState(new BlockPos(x, y, z), YyliBlock.block.getDefaultState(), 3);
						world.setBlockState(new BlockPos(x + 1, y, z), RandocrazyBlock.block.getDefaultState(), 3);
					} else {
						world.setBlockState(new BlockPos(x, y, z), RandocrazyBlock.block.getDefaultState(), 3);
					}
				}
				MinecraftForge.EVENT_BUS.unregister(this);
			}
		}.start(world, (int) 4);
	}
}
