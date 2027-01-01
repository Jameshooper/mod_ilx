package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.ModIlxMod;

public class Ambushchange2Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.COOLDOWN))) {
			if (Math.random() < 0.002) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 200, 1, false, false));
				if (world instanceof ServerLevel _level) {
					Entity entityToSpawn = ModIlxModEntities.AMBUSHENTITY.get().spawn(_level, BlockPos.containing(
							entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getX(), y,
							entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ() - 50),
							EntitySpawnReason.MOB_SUMMONED);
					if (entityToSpawn != null) {
					}
				}
				if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
						} else {
							_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
						}
					}
				}
				ModIlxMod.queueServerWork(80, () -> {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.AMBUSH_2.get().spawn(_level, BlockPos.containing(
								entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getX(), y,
								entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ() + 50),
								EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
						}
					}
					if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
							}
						}
					}
					if (Math.random() < 0.9) {
						ModIlxMod.queueServerWork(80, () -> {
							if (world instanceof ServerLevel _level) {
								Entity entityToSpawn = ModIlxModEntities.AMBUSHENTITY.get().spawn(_level, BlockPos.containing(
										entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getX(),
										y,
										entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ()
												- 50),
										EntitySpawnReason.MOB_SUMMONED);
								if (entityToSpawn != null) {
								}
							}
							if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
									} else {
										_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
									}
								}
							}
							if (Math.random() < 0.9) {
								ModIlxMod.queueServerWork(80, () -> {
									if (world instanceof ServerLevel _level) {
										Entity entityToSpawn = ModIlxModEntities.AMBUSH_2.get().spawn(_level,
												BlockPos.containing(
														entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																.getBlockPos().getX(),
														y, entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																.getBlockPos().getZ() + 50),
												EntitySpawnReason.MOB_SUMMONED);
										if (entityToSpawn != null) {
										}
									}
									if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
										if (world instanceof Level _level) {
											if (!_level.isClientSide()) {
												_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
											} else {
												_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
											}
										}
									}
									if (Math.random() < 0.8) {
										ModIlxMod.queueServerWork(80, () -> {
											if (world instanceof ServerLevel _level) {
												Entity entityToSpawn = ModIlxModEntities.AMBUSHENTITY.get().spawn(_level, BlockPos.containing(
														entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																.getBlockPos().getX(),
														y, entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																.getBlockPos().getZ() - 50),
														EntitySpawnReason.MOB_SUMMONED);
												if (entityToSpawn != null) {
												}
											}
											if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
												if (world instanceof Level _level) {
													if (!_level.isClientSide()) {
														_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
													} else {
														_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
													}
												}
											}
											if (Math.random() < 0.8) {
												ModIlxMod.queueServerWork(80, () -> {
													if (world instanceof ServerLevel _level) {
														Entity entityToSpawn = ModIlxModEntities.AMBUSH_2.get().spawn(_level,
																BlockPos.containing(entity.level()
																		.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																		.getBlockPos().getX(), y,
																		entity.level().clip(
																				new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																				.getBlockPos().getZ() + 50),
																EntitySpawnReason.MOB_SUMMONED);
														if (entityToSpawn != null) {
														}
													}
													if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
														if (world instanceof Level _level) {
															if (!_level.isClientSide()) {
																_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
															} else {
																_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
															}
														}
													}
													if (Math.random() < 0.7) {
														ModIlxMod.queueServerWork(80, () -> {
															if (world instanceof ServerLevel _level) {
																Entity entityToSpawn = ModIlxModEntities.AMBUSHENTITY.get().spawn(_level, BlockPos.containing(
																		entity.level()
																				.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE,
																						entity))
																				.getBlockPos().getX(),
																		y,
																		entity.level().clip(
																				new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)), ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																				.getBlockPos().getZ() - 50),
																		EntitySpawnReason.MOB_SUMMONED);
																if (entityToSpawn != null) {
																}
															}
															if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
																if (world instanceof Level _level) {
																	if (!_level.isClientSide()) {
																		_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
																	} else {
																		_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
																	}
																}
															}
															if (Math.random() < 0.6) {
																ModIlxMod.queueServerWork(80, () -> {
																	if (world instanceof ServerLevel _level) {
																		Entity entityToSpawn = ModIlxModEntities.AMBUSH_2
																				.get().spawn(
																						_level, BlockPos
																								.containing(
																										entity.level()
																												.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)),
																														ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																												.getBlockPos().getX(),
																										y, entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)),
																												ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ() + 50),
																						EntitySpawnReason.MOB_SUMMONED);
																		if (entityToSpawn != null) {
																		}
																	}
																	if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
																		if (world instanceof Level _level) {
																			if (!_level.isClientSide()) {
																				_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
																			} else {
																				_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
																			}
																		}
																	}
																	if (Math.random() < 0.6) {
																		ModIlxMod.queueServerWork(80, () -> {
																			if (world instanceof ServerLevel _level) {
																				Entity entityToSpawn = ModIlxModEntities.AMBUSHENTITY.get().spawn(
																						_level, BlockPos
																								.containing(
																										entity.level()
																												.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)),
																														ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																												.getBlockPos().getX(),
																										y, entity.level().clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)),
																												ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity)).getBlockPos().getZ() - 50),
																						EntitySpawnReason.MOB_SUMMONED);
																				if (entityToSpawn != null) {
																				}
																			}
																			if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
																				if (world instanceof Level _level) {
																					if (!_level.isClientSide()) {
																						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1);
																					} else {
																						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
																					}
																				}
																			}
																			if (Math.random() < 0.6) {
																				ModIlxMod.queueServerWork(80, () -> {
																					if (world instanceof ServerLevel _level) {
																						Entity entityToSpawn = ModIlxModEntities.AMBUSH_2
																								.get().spawn(
																										_level, BlockPos
																												.containing(
																														entity.level()
																																.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)),
																																		ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																																.getBlockPos().getX(),
																														y,
																														entity.level()
																																.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)),
																																		ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																																.getBlockPos().getZ() + 50),
																										EntitySpawnReason.MOB_SUMMONED);
																						if (entityToSpawn != null) {
																						}
																					}
																					if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
																						if (world instanceof Level _level) {
																							if (!_level.isClientSide()) {
																								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2,
																										1);
																							} else {
																								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
																							}
																						}
																					}
																					if (Math.random() < 0.6) {
																						ModIlxMod.queueServerWork(80, () -> {
																							if (world instanceof ServerLevel _level) {
																								Entity entityToSpawn = ModIlxModEntities.AMBUSHENTITY.get().spawn(
																										_level, BlockPos
																												.containing(
																														entity.level()
																																.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)),
																																		ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																																.getBlockPos().getX(),
																														y,
																														entity.level()
																																.clip(new ClipContext(entity.getEyePosition(1f), entity.getEyePosition(1f).add(entity.getViewVector(1f).scale(5)),
																																		ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, entity))
																																.getBlockPos().getZ() - 50),
																										EntitySpawnReason.MOB_SUMMONED);
																								if (entityToSpawn != null) {
																								}
																							}
																							if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(100 / 2d), e -> true).isEmpty()) {
																								if (world instanceof Level _level) {
																									if (!_level.isClientSide()) {
																										_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")),
																												SoundSource.NEUTRAL, 2, 1);
																									} else {
																										_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:ambush")), SoundSource.NEUTRAL, 2, 1, false);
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
						});
					}
				});
			}
		}
	}
}