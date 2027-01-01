package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModBlocks;

import java.util.Comparator;

public class TelekinesisPowerOnKeyPressedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.TELEKINESIS)) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.TELEKINESIS_ON, 1200, 1, false, false));
		}
		if (entity instanceof LivingEntity _livEnt2 && _livEnt2.hasEffect(ModIlxModMobEffects.KILLS) && !(entity instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(ModIlxModMobEffects.COOLDOWN))) {
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) >= 1000) {
				if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
					_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 120, 1, false, false));
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.enchantment_table.use")), SoundSource.NEUTRAL, 1, (float) 0.7);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.enchantment_table.use")), SoundSource.NEUTRAL, 1, (float) 0.7, false);
					}
				}
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:glitchsoundmod")), SoundSource.NEUTRAL, 1, 1);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:glitchsoundmod")), SoundSource.NEUTRAL, 1, 1, false);
					}
				}
				{
					final Vec3 _center = new Vec3(x, y, z);
					for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(6 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
						if (!(entity == entityiterator)) {
							if (entityiterator instanceof Player || entityiterator instanceof ServerPlayer) {
								{
									Entity _ent = entityiterator;
									if (_ent.level() instanceof ServerLevel _serverLevel) {
										_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 30);
									}
								}
								if (!entityiterator.isAlive()) {
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
									if (world.isEmptyBlock(BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()))) {
										world.setBlock(BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()), ModIlxModBlocks.CAT_GOLD_BLOCK.get().defaultBlockState(), 3);
									}
								}
							} else {
								if (!entityiterator.isInvulnerable()) {
									if (!entityiterator.level().isClientSide())
										entityiterator.discard();
									if (world.isEmptyBlock(BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()))) {
										world.setBlock(BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()), ModIlxModBlocks.CAT_GOLD_BLOCK.get().defaultBlockState(), 3);
									}
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.KILLSGET_5, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_6, 1, 1, false, false));
									if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_7, 1, 1, false, false));
								}
							}
						}
					}
				}
			}
		}
	}
}