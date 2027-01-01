package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class EntityhurtpluskillProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingIncomingDamageEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		execute(null, world, x, y, z, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:slaproyalebiome"))) {
			if (!(entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(ModIlxModMobEffects.HITTED_2))) {
				if (sourceentity instanceof Player) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.HITTED_2, 60, 1, false, false));
				}
				if (!entity.isAlive()) {
					if (sourceentity instanceof LivingEntity _livEnt5 && _livEnt5.hasEffect(ModIlxModMobEffects.SRKILLS)) {
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 999999,
									(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0) + 1, false, false));
					} else {
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 999999, 1, false, false));
					}
				} else {
					ModIlxMod.queueServerWork(20, () -> {
						if (!entity.isAlive()) {
							if (sourceentity instanceof LivingEntity _livEnt10 && _livEnt10.hasEffect(ModIlxModMobEffects.SRKILLS)) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 999999,
											(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0) + 1, false, false));
							} else {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 999999, 1, false, false));
							}
						} else {
							ModIlxMod.queueServerWork(20, () -> {
								if (!entity.isAlive()) {
									if (sourceentity instanceof LivingEntity _livEnt15 && _livEnt15.hasEffect(ModIlxModMobEffects.SRKILLS)) {
										if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 999999,
													(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0) + 1, false, false));
									} else {
										if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 999999, 1, false, false));
									}
								} else {
									ModIlxMod.queueServerWork(20, () -> {
										if (!entity.isAlive()) {
											if (sourceentity instanceof LivingEntity _livEnt20 && _livEnt20.hasEffect(ModIlxModMobEffects.SRKILLS)) {
												if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 999999,
															(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0) + 1, false, false));
											} else {
												if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SRKILLS, 999999, 1, false, false));
											}
										}
									});
								}
							});
						}
					});
				}
			}
		}
	}
}