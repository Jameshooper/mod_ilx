package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModEntities;

public class BeachballmadOnPotionActiveTickProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		double ticks = 0;
		ticks = ticks + 1;
		if (ticks == 40) {
			ticks = 0;
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.BEACHBALLMAD) ? _livEnt.getEffect(ModIlxModMobEffects.BEACHBALLMAD).getAmplifier() : 0) > 6) {
				for (int _i1 = 0; _i1 < 6; _i1++) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.BEACHBALLENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
				}
			} else {
				for (int _i1 = 0; _i1 < (int) (entity instanceof net.minecraft.world.entity.LivingEntity _lv && _lv.hasEffect(net.mcreator.modilx.init.ModIlxModMobEffects.BEACHBALLMAD)
						? _lv.getEffect(net.mcreator.modilx.init.ModIlxModMobEffects.BEACHBALLMAD).getAmplifier()
						: 0); _i1++) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.BEACHBALLENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
				}
			}
		}
	}
}