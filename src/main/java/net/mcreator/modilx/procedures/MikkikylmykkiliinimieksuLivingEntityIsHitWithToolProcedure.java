package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.modilx.init.ModIlxModParticleTypes;

public class MikkikylmykkiliinimieksuLivingEntityIsHitWithToolProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.KYLMYJAA.get()), x, y, z, 7, 1, 1, 1, 1);
	}
}