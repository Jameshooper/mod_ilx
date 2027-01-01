package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.GameType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

import javax.annotation.Nullable;

@EventBusSubscriber
public class OncountProcedure {
	@SubscribeEvent
	public static void onEntityAttacked(LivingDamageEvent.Pre event) {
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
		if (entity.isAlive() && sourceentity.isAlive()) {
			if (entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(ModIlxModMobEffects.COUNTERPOTION)) {
				if (!(sourceentity instanceof Player _plr3 && _plr3.gameMode() == GameType.CREATIVE)) {
					if (entity instanceof LivingEntity _entity)
						_entity.removeEffect(ModIlxModMobEffects.COUNTERPOTION);
					if (Math.random() < 0.4) {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cat_laugh")), SoundSource.NEUTRAL, 1, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cat_laugh")), SoundSource.NEUTRAL, 1, 1, false);
							}
						}
						if (entity instanceof Player _player) {
							_player.getAbilities().invulnerable = true;
							_player.onUpdateAbilities();
						}
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.STOP, 100, 1, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.STOP, 100, 1, false, false));
						ModIlxMod.queueServerWork(69, () -> {
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 300, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 300, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 300, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 300, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 300, 1, false, false));
							if (world instanceof ServerLevel _level) {
								LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
								entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
								_level.addFreshEntity(entityToSpawn);
							}
							ModIlxMod.queueServerWork(5, () -> {
								if (world instanceof ServerLevel _level) {
									LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
									entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
									_level.addFreshEntity(entityToSpawn);
								}
								ModIlxMod.queueServerWork(5, () -> {
									if (world instanceof ServerLevel _level) {
										LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
										entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
										_level.addFreshEntity(entityToSpawn);
									}
									ModIlxMod.queueServerWork(5, () -> {
										if (world instanceof ServerLevel _level) {
											LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
											entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
											_level.addFreshEntity(entityToSpawn);
										}
										ModIlxMod.queueServerWork(5, () -> {
											if (world instanceof ServerLevel _level) {
												LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
												entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
												_level.addFreshEntity(entityToSpawn);
											}
											ModIlxMod.queueServerWork(5, () -> {
												if (world instanceof ServerLevel _level) {
													LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
													entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
													_level.addFreshEntity(entityToSpawn);
												}
												ModIlxMod.queueServerWork(5, () -> {
													if (world instanceof ServerLevel _level) {
														LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
														entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
														_level.addFreshEntity(entityToSpawn);
													}
													ModIlxMod.queueServerWork(5, () -> {
														if (world instanceof ServerLevel _level) {
															LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
															entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
															_level.addFreshEntity(entityToSpawn);
														}
														ModIlxMod.queueServerWork(5, () -> {
															if (world instanceof ServerLevel _level) {
																LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
																entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ())));;
																_level.addFreshEntity(entityToSpawn);
															}
															ModIlxMod.queueServerWork(5, () -> {
																if (!(entity instanceof Player _plr50 && _plr50.gameMode() == GameType.CREATIVE)) {
																	if (entity instanceof Player _player) {
																		_player.getAbilities().invulnerable = false;
																		_player.onUpdateAbilities();
																	}
																}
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
					} else if (Math.random() < 0.7) {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:nopee")), SoundSource.NEUTRAL, 3, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:nopee")), SoundSource.NEUTRAL, 3, 1, false);
							}
						}
						if (entity instanceof Player _player) {
							_player.getAbilities().invulnerable = true;
							_player.onUpdateAbilities();
						}
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.STOP, 60, 1, false, false));
						ModIlxMod.queueServerWork(35, () -> {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:sonic")), SoundSource.NEUTRAL, 3, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:sonic")), SoundSource.NEUTRAL, 3, 1, false);
								}
							}
							ModIlxMod.queueServerWork(20, () -> {
								if (world instanceof Level _level && !_level.isClientSide())
									_level.explode(null, (entity.getX()), (entity.getY()), (entity.getZ()), 10, Level.ExplosionInteraction.NONE);
								ModIlxMod.queueServerWork(20, () -> {
									if (world instanceof Level _level && !_level.isClientSide())
										_level.explode(null, (entity.getX()), (entity.getY()), (entity.getZ()), 10, Level.ExplosionInteraction.NONE);
									ModIlxMod.queueServerWork(20, () -> {
										if (world instanceof Level _level && !_level.isClientSide())
											_level.explode(null, (entity.getX()), (entity.getY()), (entity.getZ()), 10, Level.ExplosionInteraction.NONE);
										ModIlxMod.queueServerWork(20, () -> {
											if (!(entity instanceof Player _plr78 && _plr78.gameMode() == GameType.CREATIVE)) {
												if (entity instanceof Player _player) {
													_player.getAbilities().invulnerable = false;
													_player.onUpdateAbilities();
												}
											}
										});
									});
								});
							});
						});
					} else {
						if (world instanceof ServerLevel _level) {
							LightningBolt entityToSpawn = EntityTypes.LIGHTNING_BOLT.create(_level, EntitySpawnReason.TRIGGERED);
							entityToSpawn.snapTo(Vec3.atBottomCenterOf(BlockPos.containing(entity.getX(), entity.getY(), entity.getZ())));
							entityToSpawn.setVisualOnly(true);
							_level.addFreshEntity(entityToSpawn);
						}
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.STOP, 60, 1, false, false));
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 1, false, false));
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 1, false, false));
						if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 60, 5, false, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.INVINCIBILITY, 200, 1, true, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.HELMET, 200, 14, true, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 200, 5, true, false));
						if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 5, true, false));
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:flashbang")), SoundSource.NEUTRAL, 1, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:flashbang")), SoundSource.NEUTRAL, 1, 1, false);
							}
						}
					}
				}
			}
		}
	}
}