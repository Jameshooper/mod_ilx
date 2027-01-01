package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.particles.ParticleTypes;

public class ReaperpotionOnPotionActiveTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.addParticle(ParticleTypes.SQUID_INK, x, y, z, (Math.random() - 0.5), (Math.random() - 0.5), (Math.random() - 0.5));
	}
}