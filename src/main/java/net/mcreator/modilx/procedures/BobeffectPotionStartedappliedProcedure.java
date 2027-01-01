package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModParticleTypes;
import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class BobeffectPotionStartedappliedProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		ModIlxMod.queueServerWork(35, () -> {
			if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.BOBEFFECT)) {
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.BOBPARTICLE.get()), x, (y + 0.5), z, 0, 0, 0);
				if (!world.getEntitiesOfClass(LivingEntity.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(3 / 2d), e -> true).isEmpty()) {
					if ((findEntityInWorldRange(world, LivingEntity.class, x, y, z, 3)) instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(ModIlxModMobEffects.ROBEFFECT)) {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cave2_but_loud")), SoundSource.NEUTRAL, 4, (float) 0.85);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cave2_but_loud")), SoundSource.NEUTRAL, 4, (float) 0.85, false);
							}
						}
						if (entity instanceof LivingEntity _entity)
							_entity.removeEffect(ModIlxModMobEffects.BOBEFFECT);
						if (entity instanceof LivingEntity _entity)
							_entity.removeEffect(MobEffects.BLINDNESS);
						if ((findEntityInWorldRange(world, LivingEntity.class, x, y, z, 3)) instanceof LivingEntity _entity)
							_entity.removeEffect(ModIlxModMobEffects.ROBEFFECT);
						if ((findEntityInWorldRange(world, LivingEntity.class, x, y, z, 3)) instanceof LivingEntity _entity)
							_entity.removeEffect(MobEffects.INVISIBILITY);
						if ((findEntityInWorldRange(world, LivingEntity.class, x, y, z, 3)) instanceof LivingEntity _entity)
							_entity.removeEffect(MobEffects.RESISTANCE);
						RobandbobProcedure.execute(world, x, y, z);
					} else if ((findEntityInWorldRange(world, LivingEntity.class, x, y, z, 3)) == entity) {
						if (entity.isAlive()) {
							if (world instanceof Level _level) {
								if (!_level.isClientSide()) {
									_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:bob_scream")), SoundSource.NEUTRAL, 6, 1);
								} else {
									_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:bob_scream")), SoundSource.NEUTRAL, 6, 1, false);
								}
							}
						}
						{
							Entity _ent = entity;
							if (_ent.level() instanceof ServerLevel _serverLevel) {
								_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 9999);
							}
						}
						if (entity.isAlive()) {
							{
								Entity _ent = entity;
								if (_ent.level() instanceof ServerLevel _serverLevel) {
									_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.FELL_OUT_OF_WORLD)), 999);
								}
							}
						}
					}
				}
			}
		});
	}

	private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
		return (Entity) world.getEntitiesOfClass(clazz, AABB.ofSize(new Vec3(x, y, z), range, range, range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
	}
}