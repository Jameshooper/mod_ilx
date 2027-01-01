package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerAbilitiesPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.AdvancementHolder;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.ModIlxMod;

import javax.annotation.Nullable;

import java.util.Set;
import java.util.Comparator;

@EventBusSubscriber
public class EntitydiessyhyyProcedure {
	@SubscribeEvent
	public static void onEntityDeath(LivingDeathEvent event) {
		if (event.getEntity() != null) {
			execute(event, event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), event.getEntity());
		}
	}

	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		execute(null, world, x, y, z, entity);
	}

	private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:slaproyalebiome"))) {
			if (entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(ModIlxModMobEffects.SLAPROYALEIN)) {
				if (entity instanceof Player) {
					ModIlxModVariables.WorldVariables.get(world).entititiesalive = 0;
					ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
					if (world instanceof ServerLevel _serverLevel)
						_serverLevel.getGameRules().set(GameRules.SPAWN_MOBS, true, world.getServer());
					{
						final Vec3 _center = new Vec3(x, y, z);
						for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(300 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
							if (!(entityiterator instanceof Player)) {
								if (!entityiterator.level().isClientSide())
									entityiterator.discard();
							}
						}
					}
				} else {
					ModIlxModVariables.WorldVariables.get(world).entititiesalive = ModIlxModVariables.WorldVariables.get(world).entititiesalive - 1;
					ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
					if (ModIlxModVariables.WorldVariables.get(world).entititiesalive == 1) {
						{
							final Vec3 _center = new Vec3(x, y, z);
							for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(200 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
									.toList()) {
								if (entityiterator.isAlive()) {
									if (world instanceof ServerLevel _level) {
										ItemEntity entityToSpawn = new ItemEntity(_level, (entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ()), new ItemStack(ModIlxModItems.RAHA_10000.get()));
										entityToSpawn.setPickUpDelay(1);
										_level.addFreshEntity(entityToSpawn);
									}
									if (entityiterator instanceof Player) {
										for (int _i1 = 0; _i1 < (int) (entityiterator instanceof net.minecraft.world.entity.LivingEntity _lv && _lv.hasEffect(net.mcreator.modilx.init.ModIlxModMobEffects.SRKILLS)
												? _lv.getEffect(net.mcreator.modilx.init.ModIlxModMobEffects.SRKILLS).getAmplifier()
												: 0); _i1++) {
											if (world instanceof ServerLevel _level) {
												ItemEntity entityToSpawn = new ItemEntity(_level, (entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ()), new ItemStack(ModIlxModItems.RAHA_1000.get()));
												entityToSpawn.setPickUpDelay(1);
												_level.addFreshEntity(entityToSpawn);
											}
										}
										if (entityiterator instanceof ServerPlayer _player)
											_player.sendSystemMessage(
													Component.literal(("you just won with "
															+ (new java.text.DecimalFormat("##.##")
																	.format(entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0))
															+ " kills")),
													false);
										if (entityiterator instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
											AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("mod_ilx:winner"));
											if (_adv != null) {
												AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
												if (!_ap.isDone()) {
													for (String criteria : _ap.getRemainingCriteria())
														_player.getAdvancements().award(_adv, criteria);
												}
											}
										}
										ModIlxMod.queueServerWork(100, () -> {
											if (entityiterator instanceof LivingEntity _entity)
												_entity.removeAllEffects();
											if (entityiterator instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _serverLevel) {
												ResourceKey<Level> destinationType = Level.OVERWORLD;
												if (_player.level().dimension() == destinationType)
													return;
												ServerLevel nextLevel = _serverLevel.getServer().getLevel(destinationType);
												if (nextLevel != null) {
													_player.connection.send(new ClientboundGameEventPacket(ClientboundGameEventPacket.WIN_GAME, 0));
													_player.teleportTo(nextLevel, _player.getX(), _player.getY(), _player.getZ(), Set.of(), _player.getYRot(), _player.getXRot(), true);
													_player.connection.send(new ClientboundPlayerAbilitiesPacket(_player.getAbilities()));
													for (MobEffectInstance _effectinstance : _player.getActiveEffects())
														_player.connection.send(new ClientboundUpdateMobEffectPacket(_player.getId(), _effectinstance, false));
													_player.connection.send(new ClientboundLevelEventPacket(1032, BlockPos.ZERO, 0, false));
												}
											}
										});
										if ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0) >= 5) {
											if (entityiterator instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
												AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("mod_ilx:notbad"));
												if (_adv != null) {
													AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
													if (!_ap.isDone()) {
														for (String criteria : _ap.getRemainingCriteria())
															_player.getAdvancements().award(_adv, criteria);
													}
												}
											}
										}
										if ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0) >= 10) {
											if (entityiterator instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
												AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("mod_ilx:insanekiller"));
												if (_adv != null) {
													AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
													if (!_ap.isDone()) {
														for (String criteria : _ap.getRemainingCriteria())
															_player.getAdvancements().award(_adv, criteria);
													}
												}
											}
										}
										if ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.SRKILLS) ? _livEnt.getEffect(ModIlxModMobEffects.SRKILLS).getAmplifier() : 0) >= 15) {
											if (entityiterator instanceof ServerPlayer _player && _player.level() instanceof ServerLevel _level) {
												AdvancementHolder _adv = _level.getServer().getAdvancements().get(Identifier.parse("mod_ilx:headhunter"));
												if (_adv != null) {
													AdvancementProgress _ap = _player.getAdvancements().getOrStartProgress(_adv);
													if (!_ap.isDone()) {
														for (String criteria : _ap.getRemainingCriteria())
															_player.getAdvancements().award(_adv, criteria);
													}
												}
											}
										}
									}
								}
								if (entityiterator instanceof ServerPlayer _player)
									_player.sendSystemMessage(Component.literal("mach ended"), false);
							}
						}
						ModIlxModVariables.WorldVariables.get(world).entititiesalive = 0;
						ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
						if (world instanceof ServerLevel _serverLevel)
							_serverLevel.getGameRules().set(GameRules.SPAWN_MOBS, true, world.getServer());
					} else if (ModIlxModVariables.WorldVariables.get(world).entititiesalive <= 0) {
						ModIlxModVariables.WorldVariables.get(world).entititiesalive = 0;
						ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
					}
					if (ModIlxModVariables.WorldVariables.get(world).entititiesalive == 3) {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_75")), SoundSource.NEUTRAL, 20, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_75")), SoundSource.NEUTRAL, 20, 1, false);
							}
						}
					}
				}
			}
		}
		if (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:eludemazebiome"))) {
			if (world instanceof ServerLevel _serverLevel)
				_serverLevel.getGameRules().set(GameRules.SPAWN_MOBS, true, world.getServer());
		}
	}
}