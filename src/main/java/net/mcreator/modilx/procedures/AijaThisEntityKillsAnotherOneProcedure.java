package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class AijaThisEntityKillsAnotherOneProcedure {
	public static void execute(LevelAccessor world, Entity sourceentity) {
		if (sourceentity == null)
			return;
		if (world instanceof Level _level) {
			if (!_level.isClientSide()) {
				_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 2, 1);
			} else {
				_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:tacobell")), SoundSource.NEUTRAL, 2, 1, false);
			}
		}
		if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
			_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLS, 999999999,
					(sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) + 1, false, false));
		if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 10) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_10")), SoundSource.NEUTRAL, 14, 1);
				} else {
					_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_10")), SoundSource.NEUTRAL, 14, 1, false);
				}
			}
		}
		if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 25) {
			if (sourceentity instanceof LivingEntity _entity)
				_entity.removeEffect(MobEffects.SPEED);
			ModIlxMod.queueServerWork(200, () -> {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_25")), SoundSource.NEUTRAL, 19, 1);
					} else {
						_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_25")), SoundSource.NEUTRAL, 19, 1, false);
					}
				}
				if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 999999999, 10, false, false));
			});
		}
		if ((sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) == 50) {
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_50")), SoundSource.NEUTRAL, 23, 1);
				} else {
					_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:kill_streak_50")), SoundSource.NEUTRAL, 23, 1, false);
				}
			}
			if (world instanceof Level _level) {
				if (!_level.isClientSide()) {
					_level.playSound(null, BlockPos.containing(sourceentity.getX(), sourceentity.getY(), sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL, 30, 1);
				} else {
					_level.playLocalSound((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:big_explosion")), SoundSource.NEUTRAL, 30, 1, false);
				}
			}
			{
				final Vec3 _center = new Vec3((sourceentity.getX()), (sourceentity.getY()), (sourceentity.getZ()));
				for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(36 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
					if (!(entityiterator instanceof LivingEntity _livEnt31 && _livEnt31.hasEffect(ModIlxModMobEffects.KILLS))) {
						if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 300, 1, false, false));
						if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 400, 1, false, false));
						if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
							_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 400, 3, false, false));
					}
				}
			}
		}
		if (Math.random() < 0.25) {
			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(
						new MobEffectInstance(MobEffects.STRENGTH, 999999999, (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.STRENGTH) ? _livEnt.getEffect(MobEffects.STRENGTH).getAmplifier() : 0) + 1, false, false));
		}
		if (Math.random() < 0.2) {
			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(
						new MobEffectInstance(MobEffects.SPEED, 999999999, (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.STRENGTH) ? _livEnt.getEffect(MobEffects.STRENGTH).getAmplifier() : 0) + 1, false, false));
		}
		if (Math.random() < 0.04) {
			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(
						new MobEffectInstance(MobEffects.RESISTANCE, 999999999, (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.STRENGTH) ? _livEnt.getEffect(MobEffects.STRENGTH).getAmplifier() : 0) + 1, false, false));
		}
		if (Math.random() < 0.08) {
			if (sourceentity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 999999999, (sourceentity instanceof LivingEntity _livEnt && _livEnt.hasEffect(MobEffects.STRENGTH) ? _livEnt.getEffect(MobEffects.STRENGTH).getAmplifier() : 0) + 1,
						false, false));
		}
	}
}