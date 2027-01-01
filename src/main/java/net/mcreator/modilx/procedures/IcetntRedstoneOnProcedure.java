package net.mcreator.modilx.procedures;

import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Blocks;

import net.mcreator.modilx.block.LolaBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class IcetntRedstoneOnProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure IcetntRedstoneOn!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure IcetntRedstoneOn!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure IcetntRedstoneOn!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure IcetntRedstoneOn!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		for (int index0 = 0; index0 < (int) (5); index0++) {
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
					world.setBlockState(new BlockPos(x, y, z), LolaBlock.block.getDefaultState(), 3);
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
							world.setBlockState(new BlockPos(x, y, z), Blocks.PACKED_ICE.getDefaultState(), 3);
							MinecraftForge.EVENT_BUS.unregister(this);
						}
					}.start(world, (int) 20);
					MinecraftForge.EVENT_BUS.unregister(this);
				}
			}.start(world, (int) 20);
		}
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
				if (!(world.isAirBlock(new BlockPos(x, 1 - y, z)) && (world.getBlockState(new BlockPos(x, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x, y - 1, z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x, 1 - y, 1 - z))
						&& (world.getBlockState(new BlockPos(x, y - 1, 1 - z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x, y - 1, 1 - z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x, 1 + y, z)) && (world.getBlockState(new BlockPos(x, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x, y + 1, z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x, 1 + y, 1 - z))
						&& (world.getBlockState(new BlockPos(x, y + 1, 1 - z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x, y + 1, 1 - z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x, 1 - y, 1 + z))
						&& (world.getBlockState(new BlockPos(x, y - 1, 1 + z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x, y - 1, 1 + z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x - 1, 1 - y, z))
						&& (world.getBlockState(new BlockPos(x - 1, y - 1, z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x - 1, y - 1, z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x - 1, 1 - y, 1 - z))
						&& (world.getBlockState(new BlockPos(x - 1, y - 1, 1 - z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x - 1, y - 1, 1 - z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x - 1, 1 + y, z))
						&& (world.getBlockState(new BlockPos(x - 1, y + 1, z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x - 1, y + 1, z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x - 1, 1 + y, 1 - z))
						&& (world.getBlockState(new BlockPos(x - 1, y + 1, 1 - z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x - 1, y + 1, 1 - z), Blocks.ICE.getDefaultState(), 3);
				}
				if (!(world.isAirBlock(new BlockPos(x - 1, 1 - y, 1 + z))
						&& (world.getBlockState(new BlockPos(x - 1, y - 1, 1 + z))).getBlock() == Blocks.BEDROCK)) {
					world.setBlockState(new BlockPos(x - 1, y - 1, 1 + z), Blocks.ICE.getDefaultState(), 3);
				}
				MinecraftForge.EVENT_BUS.unregister(this);
			}
		}.start(world, (int) 200);
	}
}
