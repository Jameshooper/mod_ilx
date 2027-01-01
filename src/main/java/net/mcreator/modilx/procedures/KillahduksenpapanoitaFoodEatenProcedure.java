package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

public class KillahduksenpapanoitaFoodEatenProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:flashbang")), SoundSource.NEUTRAL, 20, 1);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:flashbang")), SoundSource.NEUTRAL, 20, 1, false);
			}
		}
		ModIlxModVariables.WorldVariables.get(world).yellow = true;
		ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
		ModIlxMod.queueServerWork(60, () -> {
			ModIlxModVariables.WorldVariables.get(world).yellow = false;
			ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
		});
	}
}