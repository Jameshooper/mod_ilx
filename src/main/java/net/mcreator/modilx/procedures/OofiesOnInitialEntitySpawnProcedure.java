package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

public class OofiesOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:oof")), SoundSource.NEUTRAL, 4, 5);
			} else {
				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:oof")), SoundSource.NEUTRAL, 4, 5, false);
			}
		}
		if (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:slapbattles")) || world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:onlykillstreak"))) {
			if (!entity.level().isClientSide())
				entity.discard();
		}
	}
}