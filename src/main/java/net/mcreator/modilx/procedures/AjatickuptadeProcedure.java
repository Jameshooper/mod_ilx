package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.Holder;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModParticleTypes;
import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.entity.VioletballProjectileEntity;
import net.mcreator.modilx.entity.GoldenballProjectileEntity;
import net.mcreator.modilx.ModIlxMod;

import java.util.Optional;
import java.util.Comparator;

public class AjatickuptadeProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.KILLS)) {
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 4
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 10) {
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.REDAURA.get()), x, (y + 0.9), z, 0, 0, 0);
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.REDAURA.get()), x, (y + 0.4), z, 0, 0, 0);
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.REDAURA.get()), x, y, z, 0, 0, 0);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 4
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 10) {
				world.addParticle((SimpleParticleType) (ModIlxModParticleTypes.T_4KILLLS.get()), x, (y + 1), z, 0, 0, 0);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 9
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 25) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.FLAMESS.get()), x, y, z, 4, 0.4, 0.4, 0.4, 1);
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.FLAME, x, y, z, 5, 2, 2, 2, 0);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 25
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 50) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, x, y, z, 12, 2, 2, 2, 0);
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.SOUL, x, y, z, 8, 2, 2, 2, 0.1);
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.PARTICLE_25X.get()), x, y, z, 5, 0.4, 0.4, 0.4, 0.2);
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 49
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 75) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.LAVA, x, y, z, 20, 2, 2, 2, 0);
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.HOTOTOTOT.get()), x, y, z, 5, 0.4, 0.4, 0.4, 0.2);
				if (world instanceof ServerLevel _level) {
					ServerClockManager _clockManager = _level.getServer().clockManager();
					Optional<Holder<WorldClock>> _clock = _level.dimensionType().defaultClock();
					if (_clock.isPresent())
						_clockManager.setTotalTicks(_clock.get(), 6500);
				}
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 74
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 100) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.S_75555555555.get()), x, y, z, 10, 1, 1, 1, 0.6);
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.PORTAL, x, y, z, 10, 1.8, 1.8, 1.8, 0.6);
				if (Math.random() < 0.01 && !(entity instanceof LivingEntity _livEnt27 && _livEnt27.hasEffect(ModIlxModMobEffects.COOLDOWN))) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20, 9, false, false));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 15, 78, false, false));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 200, 1, false, false));
					ModIlxMod.queueServerWork(15, () -> {
						{
							Entity _shootFrom = entity;
							Level projectileLevel = _shootFrom.level();
							if (!projectileLevel.isClientSide()) {
								Projectile _entityToSpawn = initArrowProjectile(new VioletballProjectileEntity(ModIlxModEntities.VIOLETBALL_PROJECTILE.get(), 0, 0, 0, projectileLevel, createArrowWeaponItemStack(projectileLevel, 12, (byte) 0)),
										entity, 19, true, false, false, AbstractArrow.Pickup.DISALLOWED);
								_entityToSpawn.setPos(_shootFrom.getX(), _shootFrom.getEyeY() - 0.1, _shootFrom.getZ());
								_entityToSpawn.shoot(_shootFrom.getLookAngle().x, _shootFrom.getLookAngle().y, _shootFrom.getLookAngle().z, 1, 0);
								projectileLevel.addFreshEntity(_entityToSpawn);
							}
						}
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:baaaaaam")), SoundSource.NEUTRAL, 12, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:baaaaaam")), SoundSource.NEUTRAL, 12, 1, false);
							}
						}
					});
				}
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 99
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 250) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.GOLDENLAYOUT.get()), x, y, z, 8, 1, 1, 1, 0.6);
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.GOLDEN.get()), x, y, z, 2, 2, 2, 2, 0.6);
				if (world instanceof ServerLevel _level)
					_level.sendParticles(ParticleTypes.LANDING_HONEY, x, y, z, 12, 3, 3, 3, 0);
				if (Math.random() < 0.01 && !(entity instanceof LivingEntity _livEnt40 && _livEnt40.hasEffect(ModIlxModMobEffects.COOLDOWN))) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 160, 1, false, false));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 15, 78, false, false));
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 25, 78, false, false));
					ModIlxMod.queueServerWork(15, () -> {
						{
							Entity _shootFrom = entity;
							Level projectileLevel = _shootFrom.level();
							if (!projectileLevel.isClientSide()) {
								Projectile _entityToSpawn = initArrowProjectile(new GoldenballProjectileEntity(ModIlxModEntities.GOLDENBALL_PROJECTILE.get(), 0, 0, 0, projectileLevel, createArrowWeaponItemStack(projectileLevel, 12, (byte) 0)),
										entity, 19, true, false, false, AbstractArrow.Pickup.DISALLOWED);
								_entityToSpawn.setPos(_shootFrom.getX(), _shootFrom.getEyeY() - 0.1, _shootFrom.getZ());
								_entityToSpawn.shoot(_shootFrom.getLookAngle().x, _shootFrom.getLookAngle().y, _shootFrom.getLookAngle().z, 1, 0);
								projectileLevel.addFreshEntity(_entityToSpawn);
							}
						}
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:baaaaaam")), SoundSource.NEUTRAL, 12, 1);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:baaaaaam")), SoundSource.NEUTRAL, 12, 1, false);
							}
						}
						ModIlxMod.queueServerWork(11, () -> {
							if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 999999999, 1, false, false));
						});
					});
				}
			}
			if ((entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) > 249
					&& (entity instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.KILLS) ? _livEnt.getEffect(ModIlxModMobEffects.KILLS).getAmplifier() : 0) < 500) {
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.KILLSTREAK_250KILLS_2.get()), x, y, z, 14, 1, 1, 1, 0.6);
				if (world instanceof ServerLevel _level)
					_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.KILLSTREAK_250KILLS.get()), x, y, z, 2, 2, 2, 2, 0.6);
				if (!(entity instanceof LivingEntity _livEnt54 && _livEnt54.hasEffect(ModIlxModMobEffects.COOLDOWN))) {
					if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.COOLDOWN, 40, 1, false, false));
					if (world instanceof ServerLevel _level)
						_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.KILLSTREAK_250KILLS_2.get()), x, y, z, 10, 3, 3, 3, 1);
					if (world instanceof ServerLevel _level)
						_level.sendParticles((SimpleParticleType) (ModIlxModParticleTypes.KILLSTREAK_250KILLS.get()), x, y, z, 10, 3, 3, 3, 1);
					{
						final Vec3 _center = new Vec3(x, y, z);
						for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(10 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
							if (!(entity == entityiterator)) {
								if (!(entityiterator instanceof ItemEntity)) {
									{
										Entity _ent = entityiterator;
										if (_ent.level() instanceof ServerLevel _serverLevel) {
											_ent.hurtServer(_serverLevel, new DamageSource(world.holderOrThrow(DamageTypes.GENERIC)), 20);
										}
									}
									entityiterator.setDeltaMovement(new Vec3((entityiterator.getX() - x), 1, (entityiterator.getZ() - z)));
									if (!entityiterator.isAlive()) {
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL, 1, 1, false, false));
										if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.NEWKILL_2, 1, 1, false, false));
									}
								}
							}
						}
					}
				}
			}
		}
	}

	private static AbstractArrow initArrowProjectile(AbstractArrow entityToSpawn, Entity shooter, float damage, boolean silent, boolean fire, boolean particles, AbstractArrow.Pickup pickup) {
		entityToSpawn.setOwner(shooter);
		entityToSpawn.setBaseDamage(damage);
		if (silent)
			entityToSpawn.setSilent(true);
		if (fire)
			entityToSpawn.igniteForSeconds(100);
		if (particles)
			entityToSpawn.setCritArrow(true);
		entityToSpawn.pickup = pickup;
		return entityToSpawn;
	}

	private static ItemStack createArrowWeaponItemStack(Level level, int knockback, byte piercing) {
		ItemStack weapon = new ItemStack(Items.ARROW);
		if (knockback > 0)
			weapon.enchant(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.KNOCKBACK), knockback);
		if (piercing > 0)
			weapon.enchant(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.PIERCING), piercing);
		return weapon;
	}
}