package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModEntities;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class ProemojiiEntityIsHurtProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (entity.isAlive()) {
			if (Math.random() < 0.04) {
				if (Math.random() < 0.1) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.LOLLI.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
				} else if (Math.random() < 0.5) {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.LOLLI.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.LOLLI.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
				} else {
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.LOLLI.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.LOLLI.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
					if (world instanceof ServerLevel _level) {
						Entity entityToSpawn = ModIlxModEntities.LOLLI.get().spawn(_level, BlockPos.containing(x, y, z), EntitySpawnReason.MOB_SUMMONED);
						if (entityToSpawn != null) {
							entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
						}
					}
				}
			} else if (Math.random() < 0.03) {
				if ((findEntityInWorldRange(world, Player.class, x, y, z, 10)) instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal("i am gonna explode"), false);
				if (Math.random() < 0.1) {
					for (int _i1 = 0; _i1 < 4; _i1++) {
						ModIlxMod.queueServerWork(40, () -> {
							ModIlxMod.queueServerWork(90, () -> {
								if (world instanceof Level _level && !_level.isClientSide())
									_level.explode(null, (x + Math.random() * 10), y, (z + Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
								ModIlxMod.queueServerWork(90, () -> {
									if (world instanceof Level _level && !_level.isClientSide())
										_level.explode(null, (x - Math.random() * 10), y, (z - Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
									ModIlxMod.queueServerWork(90, () -> {
										if (world instanceof Level _level && !_level.isClientSide())
											_level.explode(null, (x + Math.random() * 10), y, (z - Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
										ModIlxMod.queueServerWork(90, () -> {
											if (world instanceof Level _level && !_level.isClientSide())
												_level.explode(null, (x - Math.random() * 10), y, (z + Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
										});
									});
								});
							});
						});
					}
				} else if (Math.random() < 0.5) {
					for (int _i1 = 0; _i1 < 2; _i1++) {
						ModIlxMod.queueServerWork(40, () -> {
							ModIlxMod.queueServerWork(90, () -> {
								if (world instanceof Level _level && !_level.isClientSide())
									_level.explode(null, (x + Math.random() * 10), y, (z + Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
								ModIlxMod.queueServerWork(90, () -> {
									if (world instanceof Level _level && !_level.isClientSide())
										_level.explode(null, (x - Math.random() * 10), y, (z - Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
									ModIlxMod.queueServerWork(90, () -> {
										if (world instanceof Level _level && !_level.isClientSide())
											_level.explode(null, (x + Math.random() * 10), y, (z - Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
										ModIlxMod.queueServerWork(90, () -> {
											if (world instanceof Level _level && !_level.isClientSide())
												_level.explode(null, (x - Math.random() * 10), y, (z + Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
										});
									});
								});
							});
						});
					}
				} else {
					for (int _i1 = 0; _i1 < 3; _i1++) {
						ModIlxMod.queueServerWork(40, () -> {
							ModIlxMod.queueServerWork(90, () -> {
								if (world instanceof Level _level && !_level.isClientSide())
									_level.explode(null, (x + Math.random() * 10), y, (z + Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
								ModIlxMod.queueServerWork(90, () -> {
									if (world instanceof Level _level && !_level.isClientSide())
										_level.explode(null, (x - Math.random() * 10), y, (z - Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
									ModIlxMod.queueServerWork(90, () -> {
										if (world instanceof Level _level && !_level.isClientSide())
											_level.explode(null, (x + Math.random() * 10), y, (z - Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
										ModIlxMod.queueServerWork(90, () -> {
											if (world instanceof Level _level && !_level.isClientSide())
												_level.explode(null, (x - Math.random() * 10), y, (z + Math.random() * 10), (float) (Math.random() * 10), Level.ExplosionInteraction.BLOCK);
										});
									});
								});
							});
						});
					}
				}
			} else if (Math.random() < 0.1) {
				if (Math.random() < 0.1) {
					if ((findEntityInWorldRange(world, Player.class, x, y, z, 4)) instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 90, 1));
				} else if (Math.random() < 0.5) {
					if ((findEntityInWorldRange(world, Player.class, x, y, z, 4)) instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.NAUSEA, 90, 7));
				} else {
					if ((findEntityInWorldRange(world, Player.class, x, y, z, 4)) instanceof LivingEntity _entity && !_entity.level().isClientSide())
						_entity.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 1));
				}
			}
		}
	}

	private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
		return (Entity) world.getEntitiesOfClass(clazz, AABB.ofSize(new Vec3(x, y, z), range, range, range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
	}
}