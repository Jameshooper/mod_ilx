package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.init.ModIlxModBlocks;

public class DominanceRightClickedInAirProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.COOLDOWN)) && world.isEmptyBlock(BlockPos.containing(x, y, z))) {
			if (world instanceof ServerLevel _level) {
				Entity entityToSpawn = ModIlxModEntities.DOMINANCEABILITYENTITY.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
				if (entityToSpawn != null) {
				}
			}
			world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.DOMINANCEBLOCK.get().defaultBlockState(), 3);
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 400, 1, false, false));
		}
	}
}