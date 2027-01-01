package net.mcreator.modilx.procedures;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.block.TrapSandstoneBlock;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class TrapSandstoneEntityWalksOnTheBlockProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure TrapSandstoneEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("x") == null) {
			if (!dependencies.containsKey("x"))
				ModIlxMod.LOGGER.warn("Failed to load dependency x for procedure TrapSandstoneEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("y") == null) {
			if (!dependencies.containsKey("y"))
				ModIlxMod.LOGGER.warn("Failed to load dependency y for procedure TrapSandstoneEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("z") == null) {
			if (!dependencies.containsKey("z"))
				ModIlxMod.LOGGER.warn("Failed to load dependency z for procedure TrapSandstoneEntityWalksOnTheBlock!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure TrapSandstoneEntityWalksOnTheBlock!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		double x = dependencies.get("x") instanceof Integer ? (int) dependencies.get("x") : (double) dependencies.get("x");
		double y = dependencies.get("y") instanceof Integer ? (int) dependencies.get("y") : (double) dependencies.get("y");
		double z = dependencies.get("z") instanceof Integer ? (int) dependencies.get("z") : (double) dependencies.get("z");
		Entity entity = (Entity) dependencies.get("entity");
		if (entity instanceof PlayerEntity || entity instanceof ServerPlayerEntity) {
			world.destroyBlock(new BlockPos(x, y, z), false);
			if (world instanceof World && !world.isRemote()) {
				((World) world).playSound(null, new BlockPos(x, y, z),
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.destroy")),
						SoundCategory.NEUTRAL, (float) 1, (float) 1);
			} else {
				((World) world).playSound(x, y, z,
						(net.minecraft.util.SoundEvent) ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.anvil.destroy")),
						SoundCategory.NEUTRAL, (float) 1, (float) 1, false);
			}
			if ((world.getBlockState(new BlockPos(x + 1, y, z))).getBlock() == TrapSandstoneBlock.block) {
				world.destroyBlock(new BlockPos(x + 1, y, z), false);
			}
			if ((world.getBlockState(new BlockPos(x - 1, y, z))).getBlock() == TrapSandstoneBlock.block) {
				world.destroyBlock(new BlockPos(x - 1, y, z), false);
			}
			if ((world.getBlockState(new BlockPos(x, y, z - 1))).getBlock() == TrapSandstoneBlock.block) {
				world.destroyBlock(new BlockPos(x, y, z - 1), false);
			}
			if ((world.getBlockState(new BlockPos(x, y, z + 1))).getBlock() == TrapSandstoneBlock.block) {
				world.destroyBlock(new BlockPos(x, y, z + 1), false);
			}
			if ((world.getBlockState(new BlockPos(x + 1, y, z + 1))).getBlock() == TrapSandstoneBlock.block) {
				world.destroyBlock(new BlockPos(x + 1, y, z + 1), false);
			}
			if ((world.getBlockState(new BlockPos(x - 1, y, z - 1))).getBlock() == TrapSandstoneBlock.block) {
				world.destroyBlock(new BlockPos(x - 1, y, z - 1), false);
			}
			if ((world.getBlockState(new BlockPos(x + 1, y, z - 1))).getBlock() == TrapSandstoneBlock.block) {
				world.destroyBlock(new BlockPos(x + 1, y, z - 1), false);
			}
			if ((world.getBlockState(new BlockPos(x - 1, y, z + 1))).getBlock() == TrapSandstoneBlock.block) {
				world.destroyBlock(new BlockPos(x - 1, y, z + 1), false);
			}
		}
	}
}
