package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.ModIlxMod;

public class SauleusOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y + 1, z)) > 13) {
			ModIlxMod.queueServerWork(20, () -> {
				if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y + 1, z)) > 13) {
					ModIlxMod.queueServerWork(20, () -> {
						if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y + 1, z)) > 13) {
							ModIlxMod.queueServerWork(20, () -> {
								if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y + 1, z)) > 13) {
									ModIlxMod.queueServerWork(20, () -> {
										if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y + 1, z)) > 13) {
											ModIlxMod.queueServerWork(20, () -> {
												if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y + 1, z)) > 13) {
													ModIlxMod.queueServerWork(20, () -> {
														if (world.getMaxLocalRawBrightness(BlockPos.containing(x, y + 1, z)) > 13) {
															if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SAULAISUUS, 40, 1, false, false));
														}
													});
												}
											});
										}
									});
								}
							});
						}
					});
				}
			});
		}
		if (Math.random() < 0.02) {
			if (world instanceof ServerLevel _level) {
				ItemEntity entityToSpawn = new ItemEntity(_level, x, y, z, new ItemStack(ModIlxModItems.ONION.get()));
				entityToSpawn.setPickUpDelay(10);
				_level.addFreshEntity(entityToSpawn);
			}
		}
		if (Math.random() < 0.02) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.HELMET, 100, 10, false, false));
		}
	}
}