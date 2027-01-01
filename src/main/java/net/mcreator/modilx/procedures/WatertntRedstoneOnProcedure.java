package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.CommandSource;

import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

public class WatertntRedstoneOnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		for (int _i1 = 0; _i1 < 5; _i1++) {
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.LOLA.get().defaultBlockState(), 3);
			ModIlxMod.queueServerWork(10, () -> {
				world.setBlock(BlockPos.containing(x, y, z), Blocks.LAPIS_BLOCK.defaultBlockState(), 3);
			});
		}
		ModIlxMod.queueServerWork(50, () -> {
			world.setBlock(BlockPos.containing(x, y, z), Blocks.AIR.defaultBlockState(), 3);
			if (world instanceof ServerLevel _level)
				_level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, LevelBasedPermissionSet.OWNER, Component.literal(""), _level.getServer()).withSuppressedOutput(),
						"fill ~50 ~50 ~50 ~-50 ~49 ~-50 water");
		});
	}
}