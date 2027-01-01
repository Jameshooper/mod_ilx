package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.modilx.init.ModIlxModParticleTypes;
import net.mcreator.modilx.ModIlxMod;

public class RobandbobProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.BOBGOING.get()), x, y, (z + 1), 0, 0, 0);
		world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.ROBGOING.get()), x, y, (z - 1), 0, 0, 0);
		ModIlxMod.queueServerWork(80, () -> {
			if (world instanceof Level _level && !_level.isClientSide())
				_level.explode(null, x, y, z, 40, Level.ExplosionInteraction.NONE);
		});
	}
}