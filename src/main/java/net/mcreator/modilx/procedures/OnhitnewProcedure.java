package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.init.ModIlxModGameRules;
import net.mcreator.modilx.ModIlxMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class OnhitnewProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingIncomingDamageEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity(), event.getSource().getEntity());
		}
	}

	public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
		execute(null, world, entity, sourceentity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get() && !(entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(ModIlxModMobEffects.HITTED))
				&& entity.isAlive()) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.HITTED, 81, 1, false, false));
			ModIlxMod.queueServerWork(10, () -> {
				if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get() && entity instanceof LivingEntity _livEnt7 && _livEnt7.hasEffect(ModIlxModMobEffects.HITTED)
						&& !entity.isAlive()) {
					if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
					if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
					if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
					if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
					if (world instanceof ServerLevel _serverLevelGR13 && _serverLevelGR13.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get())) {
						if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
								&& 9 < (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0)) {
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSPAM,
										entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0, 1, false, false));
						}
					}
				} else {
					ModIlxMod.queueServerWork(10, () -> {
						if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get() && entity instanceof LivingEntity _livEnt21
								&& _livEnt21.hasEffect(ModIlxModMobEffects.HITTED) && !entity.isAlive()) {
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
							if (world instanceof ServerLevel _serverLevelGR27 && _serverLevelGR27.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get())) {
								if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
										&& 9 < (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0)) {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSPAM,
												entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0, 1, false, false));
								}
							}
						} else {
							ModIlxMod.queueServerWork(10, () -> {
								if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get() && entity instanceof LivingEntity _livEnt35
										&& _livEnt35.hasEffect(ModIlxModMobEffects.HITTED) && !entity.isAlive()) {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
									if (world instanceof ServerLevel _serverLevelGR41 && _serverLevelGR41.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get())) {
										if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
												&& 9 < (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0)) {
											if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSPAM,
														entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0, 1, false, false));
										}
									}
								} else {
									ModIlxMod.queueServerWork(10, () -> {
										if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get() && entity instanceof LivingEntity _livEnt49
												&& _livEnt49.hasEffect(ModIlxModMobEffects.HITTED) && !entity.isAlive()) {
											if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
											if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
											if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
											if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
											if (world instanceof ServerLevel _serverLevelGR55 && _serverLevelGR55.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get())) {
												if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
														&& 9 < (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0)) {
													if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSPAM,
																entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0, 1, false, false));
												}
											}
										} else {
											ModIlxMod.queueServerWork(10, () -> {
												if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get() && entity instanceof LivingEntity _livEnt63
														&& _livEnt63.hasEffect(ModIlxModMobEffects.HITTED) && !entity.isAlive()) {
													if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
													if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
													if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
													if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
													if (world instanceof ServerLevel _serverLevelGR69 && _serverLevelGR69.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get())) {
														if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
																&& 9 < (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0)) {
															if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSPAM,
																		entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0, 1, false, false));
														}
													}
												} else {
													ModIlxMod.queueServerWork(10, () -> {
														if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get() && entity instanceof LivingEntity _livEnt77
																&& _livEnt77.hasEffect(ModIlxModMobEffects.HITTED) && !entity.isAlive()) {
															if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
															if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
															if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
															if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
															if (world instanceof ServerLevel _serverLevelGR83 && _serverLevelGR83.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get())) {
																if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
																		&& 9 < (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0)) {
																	if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																		_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSPAM,
																				entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0, 1, false,
																				false));
																}
															}
														} else {
															ModIlxMod.queueServerWork(10, () -> {
																if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get() && entity instanceof LivingEntity _livEnt91
																		&& _livEnt91.hasEffect(ModIlxModMobEffects.HITTED) && !entity.isAlive()) {
																	if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																		_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
																	if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																		_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
																	if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																		_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
																	if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																		_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
																	if (world instanceof ServerLevel _serverLevelGR97 && _serverLevelGR97.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get())) {
																		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
																				&& 9 < (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0)) {
																			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSPAM,
																						entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0, 1,
																						false, false));
																		}
																	}
																} else {
																	ModIlxMod.queueServerWork(10, () -> {
																		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
																				&& entity instanceof LivingEntity _livEnt105 && _livEnt105.hasEffect(ModIlxModMobEffects.HITTED) && !entity.isAlive()) {
																			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
																			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
																			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
																			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
																			if (world instanceof ServerLevel _serverLevelGR111 && _serverLevelGR111.getGameRules().get(ModIlxModGameRules.CANSTEALKILLS.get())) {
																				if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()
																						&& 9 < (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS)
																								? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier()
																								: 0)) {
																					if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSPAM,
																								entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0,
																								1, false, false));
																				}
																			}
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
					});
				}
			});
		}
	}
}