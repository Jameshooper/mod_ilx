package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class SlaproyalePlayerEntersDimensionProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		{
			final Vec3 _center = new Vec3(50, 100, 50);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(500 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (!(entityiterator instanceof Player)) {
					if (!entityiterator.level().isClientSide())
						entityiterator.discard();
				}
			}
		}
		if (world instanceof ServerLevel _serverLevel)
			_serverLevel.getGameRules().set(GameRules.SPAWN_MOBS, false, world.getServer());
		ModIlxMod.queueServerWork(40, () -> {
			{
				Entity _ent = entity;
				double _tx = 0;
				double _ty = 150;
				double _tz = 0;
				_ent.teleportTo(_tx, _ty, _tz);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
			}
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 400, 2, false, false));
			if (world instanceof ServerLevel _serverworld) {
				StructureTemplate template = _serverworld.getStructureTemplateManager().getOrCreate(Identifier.fromNamespaceAndPath("mod_ilx", "slaproyaleplace40"));
				if (template != null) {
					template.placeInWorld(_serverworld, new BlockPos(-21, 100, -21), new BlockPos(-21, 100, -21), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.getRandom(), 3);
				}
			}
			ModIlxMod.queueServerWork(20, () -> {
				for (int _i1 = 0; _i1 < 31 - world.players().size(); _i1++) {
					SpawnrandomentityProcedure.execute(world, Math.random() * 40 - 20, 150, Math.random() * 40 - 20);
				}
				ModIlxMod.queueServerWork(1, () -> {
					{
						final Vec3 _center = new Vec3(50, 150, 50);
						for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(500 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
							if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 400, 1, false, false));
							if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
								_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SLAPROYALEIN, 999999, 1, false, false));
							if (!(entityiterator instanceof Player)) {
								if (Math.random() < 0.5) {
									if (Math.random() < 0.5) {
										entityiterator.setCustomName(Component.literal("stupid"));
									} else {
										entityiterator.setCustomName(Component.literal("hevos hullu"));
									}
								} else {
									if (Math.random() < 0.5) {
										entityiterator.setCustomName(Component.literal("voittaja"));
									} else {
										if (Math.random() < 0.5) {
											entityiterator.setCustomName(Component.literal("ultra pro"));
										} else {
											entityiterator.setCustomName(Component.literal("noob"));
										}
									}
								}
							}
						}
					}
				});
				ModIlxModVariables.WorldVariables.get(world).entititiesalive = 30;
				ModIlxModVariables.WorldVariables.get(world).markSyncDirty();
			});
			ModIlxMod.queueServerWork(500, () -> {
				if (entity.isAlive() && ModIlxModVariables.WorldVariables.get(world).entititiesalive <= 5) {
					if (!(ModIlxModVariables.WorldVariables.get(world).entititiesalive <= 1)) {
						for (int _i1 = 0; _i1 < (int) (ModIlxModVariables.WorldVariables.get(world).entititiesalive - 1); _i1++) {
							SpawnrandomentityProcedure.execute(world, Math.random() * 40 - 20, 150, Math.random() * 40 - 20);
						}
						ModIlxMod.queueServerWork(1, () -> {
							{
								final Vec3 _center = new Vec3(50, 150, 50);
								for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(500 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
										.toList()) {
									if (!(entityiterator instanceof LivingEntity _livEnt20 && _livEnt20.hasEffect(ModIlxModMobEffects.SLAPROYALEIN))) {
										if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 400, 1, false, false));
										if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
											_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.SLAPROYALEIN, 999999, 1, false, false));
										if (!(entityiterator instanceof Player)) {
											entityiterator.setCustomName(Component.literal("a"));
										}
									}
								}
							}
						});
					}
				}
			});
		});
	}
}