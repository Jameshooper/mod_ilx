package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.particles.SimpleParticleType;

import net.mcreator.modilx.init.ModIlxModParticleTypes;

public class DrawnessOnPotionActiveTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.PARTLKUL.get()), x, y, z, 0, 0, 0);
	}
}