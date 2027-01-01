package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.modilx.init.ModIlxModParticleTypes;

public class UnoreversepotionOnPotionActiveTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.UNOPARTICLE.get()), x, (y + 3), z, 0, 0, 0);
	}
}