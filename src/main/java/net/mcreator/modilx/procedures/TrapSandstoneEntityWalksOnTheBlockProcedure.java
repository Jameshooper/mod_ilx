package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModBlocks;

public class TrapSandstoneEntityWalksOnTheBlockProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player || entity instanceof ServerPlayer) {
			world.destroyBlock(BlockPos.containing(x, y, z), false);
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.anvil.destroy")), SoundSource.NEUTRAL, 1, 1);
				} else {
					_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.anvil.destroy")), SoundSource.NEUTRAL, 1, 1, false);
				}
			}
			if ((world.getBlockState(BlockPos.containing(x + 1, y, z))).getBlock() == ModIlxModBlocks.TRAP_SANDSTONE.get()) {
				world.destroyBlock(BlockPos.containing(x + 1, y, z), false);
			}
			if ((world.getBlockState(BlockPos.containing(x - 1, y, z))).getBlock() == ModIlxModBlocks.TRAP_SANDSTONE.get()) {
				world.destroyBlock(BlockPos.containing(x - 1, y, z), false);
			}
			if ((world.getBlockState(BlockPos.containing(x, y, z - 1))).getBlock() == ModIlxModBlocks.TRAP_SANDSTONE.get()) {
				world.destroyBlock(BlockPos.containing(x, y, z - 1), false);
			}
			if ((world.getBlockState(BlockPos.containing(x, y, z + 1))).getBlock() == ModIlxModBlocks.TRAP_SANDSTONE.get()) {
				world.destroyBlock(BlockPos.containing(x, y, z + 1), false);
			}
			if ((world.getBlockState(BlockPos.containing(x + 1, y, z + 1))).getBlock() == ModIlxModBlocks.TRAP_SANDSTONE.get()) {
				world.destroyBlock(BlockPos.containing(x + 1, y, z + 1), false);
			}
			if ((world.getBlockState(BlockPos.containing(x - 1, y, z - 1))).getBlock() == ModIlxModBlocks.TRAP_SANDSTONE.get()) {
				world.destroyBlock(BlockPos.containing(x - 1, y, z - 1), false);
			}
			if ((world.getBlockState(BlockPos.containing(x + 1, y, z - 1))).getBlock() == ModIlxModBlocks.TRAP_SANDSTONE.get()) {
				world.destroyBlock(BlockPos.containing(x + 1, y, z - 1), false);
			}
			if ((world.getBlockState(BlockPos.containing(x - 1, y, z + 1))).getBlock() == ModIlxModBlocks.TRAP_SANDSTONE.get()) {
				world.destroyBlock(BlockPos.containing(x - 1, y, z + 1), false);
			}
		}
	}
}