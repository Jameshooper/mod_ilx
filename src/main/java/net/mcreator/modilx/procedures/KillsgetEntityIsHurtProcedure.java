package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModParticleTypes;
import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class KillsgetEntityIsHurtProcedure {
	public static void execute(LevelAccessor world, Entity entity, Entity sourceentity) {
		if (entity == null || sourceentity == null)
			return;
		if (entity.getPersistentData().getDoubleOr("valuekill", 0) == 0) {
			for (int _i1 = 0; _i1 < 100; _i1++) {
				ModIlxMod.queueServerWork(1, () -> {
					if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()) {
						if (true) {
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 5) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killls5")), SoundSource.NEUTRAL, 9,
												1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killls5")), SoundSource.NEUTRAL, 9, 1, false);
									}
								}
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 10) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_10")),
												SoundSource.NEUTRAL, 9, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_10")), SoundSource.NEUTRAL, 9, 1, false);
									}
								}
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 25) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_25")),
												SoundSource.NEUTRAL, 12, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_25")), SoundSource.NEUTRAL, 12, 1, false);
									}
								}
								if (sourceentity instanceof LivingEntity _entity)
									_entity.removeEffect(MobEffects.SPEED);
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 200, 2, false, false));
								ModIlxMod.queueServerWork(200, () -> {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 10, false, false));
								});
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 50) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_50")),
												SoundSource.NEUTRAL, 16, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_50")), SoundSource.NEUTRAL, 16, 1, false);
									}
								}
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL,
												16, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL, 16, 1, false);
									}
								}
								if (sourceentity instanceof LivingEntity _entity)
									_entity.removeEffect(MobEffects.SPEED);
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 20, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, 6, false, false));
								ModIlxMod.queueServerWork(1, () -> {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 9, false, false));
								});
								{
									final Vec3 _center = new Vec3((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()));
									for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(100 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
											.toList()) {
										if (!(sourceentity == entityiterator)) {
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 2000, 7));
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 500, 4));
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 500, 1));
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 600, 3));
										}
									}
								}
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 75) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_75")),
												SoundSource.NEUTRAL, 20, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_75")), SoundSource.NEUTRAL, 20, 1, false);
									}
								}
								if (sourceentity instanceof ServerPlayer _player)
									_player.sendSystemMessage(Component.literal("new ability unlocked"), false);
								if (sourceentity instanceof LivingEntity _entity)
									_entity.removeEffect(MobEffects.SPEED);
								if (sourceentity instanceof LivingEntity _entity)
									_entity.removeEffect(MobEffects.STRENGTH);
								ModIlxMod.queueServerWork(1, () -> {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 3, false, false));
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 2, false, false));
								});
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 100) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_100")),
												SoundSource.NEUTRAL, 25, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_100")), SoundSource.NEUTRAL, 25, 1,
												false);
									}
								}
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 999999999, 1, false, false));
								ModIlxMod.queueServerWork(640, () -> {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 25, false, false));
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 34, false, false));
								});
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 250) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:aud20230310")), SoundSource.NEUTRAL,
												25, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:aud20230310")), SoundSource.NEUTRAL, 25, 1, false);
									}
								}
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 999999999, 1, false, false));
							}
						}
						if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()) {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killstreak_kill")), SoundSource.NEUTRAL,
											4, 1);
								} else {
									_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killstreak_kill")), SoundSource.NEUTRAL, 4, 1, false);
								}
							}
							if (world instanceof ServerLevel _level)
								_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.EFEFEFECTRED.get()), (sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), 50, 1.2, 1.2, 1.2, 0.8);
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 20, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20, 1, false, false));
							if (!(sourceentity instanceof LivingEntity _livEnt83 && _livEnt83.hasEffect(ModIlxModMobEffects.KILLS))) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLS, 999999999, 1));
								if (sourceentity instanceof ServerPlayer _player)
									_player.sendSystemMessage(Component.literal((new java.text.DecimalFormat("##.##")
											.format(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0))), true);
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 9,
												1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 9, 1, false);
									}
								}
								sourceentity.setCustomName(Component.literal(
										(new java.text.DecimalFormat("##.##").format(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0))));
							} else {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLS, 999999999,
											(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) + 1));
								if (sourceentity instanceof ServerPlayer _player)
									_player.sendSystemMessage(Component.literal((new java.text.DecimalFormat("##.##")
											.format(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0))), true);
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 9,
												1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 9, 1, false);
									}
								}
								sourceentity.setCustomName(Component.literal(
										(new java.text.DecimalFormat("##.##").format(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0))));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 10) {
								if (Math.random() < 0.33) {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999,
												(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.STRENGTH) ? _livEnt.getEffect(MobEffects.STRENGTH).getAmplifier() : 0) + 1, false, false));
								}
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 25
									&& (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 50
									|| (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 75) {
								if (Math.random() < 0.3) {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999,
												(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.SPEED) ? _livEnt.getEffect(MobEffects.SPEED).getAmplifier() : 0) + 1, false, false));
								}
							}
						}
						ModIlxMod.queueServerWork(1, () -> {
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 1) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 1, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 2) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 2, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 4) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 1, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 5) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 2, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 3, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 7) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 4, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 9) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 3, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 5, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 10) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 999999999, 1, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 5, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, 1, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 999999999, 1, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, 2, false, false));
								(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), 3);
								(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_ASPECT), 1);
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 18) {
								(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), 12);
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 25) {
								EnchantmentHelper.updateEnchantments((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY),
										mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_ASPECT))));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 34) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, 4, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 50) {
								(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), 32);
							}
						});
					}
				});
			}
		} else {
			for (int _i1 = 0; _i1 < (int) entity.getPersistentData().getDoubleOr("valuekill", 0); _i1++) {
				ModIlxMod.queueServerWork(1, () -> {
					if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()) {
						if (true) {
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 5) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killls5")), SoundSource.NEUTRAL, 9,
												1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killls5")), SoundSource.NEUTRAL, 9, 1, false);
									}
								}
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 10) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_10")),
												SoundSource.NEUTRAL, 9, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_10")), SoundSource.NEUTRAL, 9, 1, false);
									}
								}
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 25) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_25")),
												SoundSource.NEUTRAL, 12, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_25")), SoundSource.NEUTRAL, 12, 1, false);
									}
								}
								if (sourceentity instanceof LivingEntity _entity)
									_entity.removeEffect(MobEffects.SPEED);
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 200, 2, false, false));
								ModIlxMod.queueServerWork(200, () -> {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 10, false, false));
								});
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 50) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_50")),
												SoundSource.NEUTRAL, 16, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_50")), SoundSource.NEUTRAL, 16, 1, false);
									}
								}
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL,
												16, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL, 16, 1, false);
									}
								}
								if (sourceentity instanceof LivingEntity _entity)
									_entity.removeEffect(MobEffects.SPEED);
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 20, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, 6, false, false));
								ModIlxMod.queueServerWork(1, () -> {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 9, false, false));
								});
								{
									final Vec3 _center = new Vec3((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()));
									for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(100 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
											.toList()) {
										if (!(sourceentity == entityiterator)) {
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 2000, 7));
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 500, 4));
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 500, 1));
											if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
												_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 600, 3));
										}
									}
								}
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 75) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_75")),
												SoundSource.NEUTRAL, 20, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_75")), SoundSource.NEUTRAL, 20, 1, false);
									}
								}
								if (sourceentity instanceof ServerPlayer _player)
									_player.sendSystemMessage(Component.literal("new ability unlocked"), false);
								if (sourceentity instanceof LivingEntity _entity)
									_entity.removeEffect(MobEffects.SPEED);
								if (sourceentity instanceof LivingEntity _entity)
									_entity.removeEffect(MobEffects.STRENGTH);
								ModIlxMod.queueServerWork(1, () -> {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 3, false, false));
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 2, false, false));
								});
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 100) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_100")),
												SoundSource.NEUTRAL, 25, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_100")), SoundSource.NEUTRAL, 25, 1,
												false);
									}
								}
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 999999999, 1, false, false));
								ModIlxMod.queueServerWork(640, () -> {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 25, false, false));
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 34, false, false));
								});
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 250) {
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:aud20230310")), SoundSource.NEUTRAL,
												25, 1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:aud20230310")), SoundSource.NEUTRAL, 25, 1, false);
									}
								}
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 999999999, 1, false, false));
							}
						}
						if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()) {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killstreak_kill")), SoundSource.NEUTRAL,
											4, 1);
								} else {
									_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killstreak_kill")), SoundSource.NEUTRAL, 4, 1, false);
								}
							}
							if (world instanceof ServerLevel _level)
								_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.EFEFEFECTRED.get()), (sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), 50, 1.2, 1.2, 1.2, 0.8);
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 20, 1, false, false));
							if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20, 1, false, false));
							if (!(sourceentity instanceof LivingEntity _livEnt231 && _livEnt231.hasEffect(ModIlxModMobEffects.KILLS))) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLS, 999999999, 1));
								if (sourceentity instanceof ServerPlayer _player)
									_player.sendSystemMessage(Component.literal((new java.text.DecimalFormat("##.##")
											.format(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0))), true);
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 9,
												1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 9, 1, false);
									}
								}
								sourceentity.setCustomName(Component.literal(
										(new java.text.DecimalFormat("##.##").format(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0))));
							} else {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLS, 999999999,
											(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) + 1));
								if (sourceentity instanceof ServerPlayer _player)
									_player.sendSystemMessage(Component.literal((new java.text.DecimalFormat("##.##")
											.format(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0))), true);
								if (world instanceof Level _level) {
									if (!_level.isClientSide()) {
										_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 9,
												1);
									} else {
										_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 9, 1, false);
									}
								}
								sourceentity.setCustomName(Component.literal(
										(new java.text.DecimalFormat("##.##").format(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0))));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 10) {
								if (Math.random() < 0.33) {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999,
												(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.STRENGTH) ? _livEnt.getEffect(MobEffects.STRENGTH).getAmplifier() : 0) + 1, false, false));
								}
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 25
									&& (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 50
									|| (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 75) {
								if (Math.random() < 0.3) {
									if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999,
												(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.SPEED) ? _livEnt.getEffect(MobEffects.SPEED).getAmplifier() : 0) + 1, false, false));
								}
							}
						}
						ModIlxMod.queueServerWork(1, () -> {
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 1) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 1, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 2) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 2, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 4) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 1, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 5) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 2, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 3, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 7) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 4, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 9) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 3, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 5, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 10) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.GLOWING, 999999999, 1, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.SPEED, 999999999, 5, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, 1, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 999999999, 1, false, false));
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, 2, false, false));
								(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), 3);
								(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_ASPECT), 1);
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 18) {
								(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), 12);
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 25) {
								EnchantmentHelper.updateEnchantments((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY),
										mutableEnchantments -> mutableEnchantments.removeIf(enchantment -> enchantment.is(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FIRE_ASPECT))));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 34) {
								if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
									_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, 4, false, false));
							}
							if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 50) {
								(sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).enchant(world.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), 32);
							}
						});
					}
				});
			}
		}
	}
}