package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.modilx.init.ModIlxModParticleTypes;

public class GoldenballWhileBulletFlyingTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.GOLDEN.get()), x, y, z, 10, 1, 1, 1, 0.2);
	}
}