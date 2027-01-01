package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class OnkilledProcedure {
	public static void execute(LevelAccessor world, Entity sourceentity) {
		if (sourceentity == null)
			return;
		if ((sourceentity instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.KILLSTREAK.get()) {
			if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 5) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killls5")), SoundSource.NEUTRAL, 9, 1);
					} else {
						_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:killls5")), SoundSource.NEUTRAL, 9, 1, false);
					}
				}
			}
			if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 10) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_10")), SoundSource.NEUTRAL, 9, 1);
					} else {
						_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_10")), SoundSource.NEUTRAL, 9, 1, false);
					}
				}
			}
			if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 25) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_25")), SoundSource.NEUTRAL, 12, 1);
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
						_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_50")), SoundSource.NEUTRAL, 16, 1);
					} else {
						_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_50")), SoundSource.NEUTRAL, 16, 1, false);
					}
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL, 16, 1);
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
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(100 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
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
						_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_75")), SoundSource.NEUTRAL, 20, 1);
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
				ModIlxMod.queueServerWork(40, () -> {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_100")), SoundSource.NEUTRAL, 25, 1);
						} else {
							_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_100")), SoundSource.NEUTRAL, 25, 1, false);
						}
					}
				});
				if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 999999999, 1, false, false));
				ModIlxMod.queueServerWork(2, () -> {
					if (world instanceof Level _level) {
						if (!_level.isClientSide()) {
							_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:flashbang")), SoundSource.NEUTRAL, 25, 1);
						} else {
							_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:flashbang")), SoundSource.NEUTRAL, 25, 1, false);
						}
					}
				});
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
						_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:aud20230310")), SoundSource.NEUTRAL, 25, 1);
					} else {
						_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:aud20230310")), SoundSource.NEUTRAL, 25, 1, false);
					}
				}
				if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.SATURATION, 999999999, 1, false, false));
			}
		}
	}
}