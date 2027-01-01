package net.mcreator.modilx.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.ModIlxMod;

public class Buy50kills2Procedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player)
			_player.closeContainer();
		if ((entity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()) {
			ModIlxMod.queueServerWork(3, () -> {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
				ModIlxMod.queueServerWork(3, () -> {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
					ModIlxMod.queueServerWork(3, () -> {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
						ModIlxMod.queueServerWork(3, () -> {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
							ModIlxMod.queueServerWork(3, () -> {
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
								ModIlxMod.queueServerWork(3, () -> {
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
									ModIlxMod.queueServerWork(3, () -> {
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
										ModIlxMod.queueServerWork(3, () -> {
											if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
											if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
											ModIlxMod.queueServerWork(3, () -> {
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
												ModIlxMod.queueServerWork(3, () -> {
													if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
													if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
												});
											});
										});
									});
								});
							});
						});
					});
				});
			});
			ModIlxMod.queueServerWork(27, () -> {
				ModIlxMod.queueServerWork(3, () -> {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
					ModIlxMod.queueServerWork(3, () -> {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
						ModIlxMod.queueServerWork(3, () -> {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
							ModIlxMod.queueServerWork(3, () -> {
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
								ModIlxMod.queueServerWork(3, () -> {
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
									ModIlxMod.queueServerWork(3, () -> {
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
										ModIlxMod.queueServerWork(3, () -> {
											if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
											if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
											ModIlxMod.queueServerWork(3, () -> {
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
												ModIlxMod.queueServerWork(3, () -> {
													if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
													if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
													ModIlxMod.queueServerWork(3, () -> {
														if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
															_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
														if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
															_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
													});
												});
											});
										});
									});
								});
							});
						});
					});
				});
				ModIlxMod.queueServerWork(27, () -> {
					ModIlxMod.queueServerWork(3, () -> {
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
						ModIlxMod.queueServerWork(3, () -> {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
							ModIlxMod.queueServerWork(3, () -> {
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
								ModIlxMod.queueServerWork(3, () -> {
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
									ModIlxMod.queueServerWork(3, () -> {
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
										ModIlxMod.queueServerWork(3, () -> {
											if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
											if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
											ModIlxMod.queueServerWork(3, () -> {
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
												ModIlxMod.queueServerWork(3, () -> {
													if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
													if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
													ModIlxMod.queueServerWork(3, () -> {
														if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
															_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.HELMET, 1, 1, false, false));
														if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
															_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
														ModIlxMod.queueServerWork(3, () -> {
															if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
															if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
														});
													});
												});
											});
										});
									});
								});
							});
						});
					});
					ModIlxMod.queueServerWork(27, () -> {
						ModIlxMod.queueServerWork(3, () -> {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
							ModIlxMod.queueServerWork(3, () -> {
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
								if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
								ModIlxMod.queueServerWork(3, () -> {
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
									ModIlxMod.queueServerWork(3, () -> {
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
										ModIlxMod.queueServerWork(3, () -> {
											if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
											if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
											ModIlxMod.queueServerWork(3, () -> {
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
												if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
													_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
												ModIlxMod.queueServerWork(3, () -> {
													if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
													if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
														_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
													ModIlxMod.queueServerWork(3, () -> {
														if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
															_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
														if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
															_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
														ModIlxMod.queueServerWork(3, () -> {
															if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.HELMET, 1, 1, false, false));
															if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
															ModIlxMod.queueServerWork(3, () -> {
																if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																	_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
																if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
																	_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
															});
														});
													});
												});
											});
										});
									});
								});
							});
						});
					});
				});
			});
		}
	}
}