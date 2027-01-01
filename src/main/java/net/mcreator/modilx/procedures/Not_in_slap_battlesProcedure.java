package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;

public class Not_in_slap_battlesProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:slapbattles")) || world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:onlykillstreak"))) {
			if (!entity.level().isClientSide())
				entity.discard();
		}
	}
}