package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModBlocks;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class UnknowncrystalNeighbourBlockChangesProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		ModIlxMod.queueServerWork(100, () -> {
			if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModIlxModBlocks.UNKNOWNCRYSTAL.get()) {
				if (world instanceof Level _level) {
					if (!_level.isClientSide()) {
						_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.end_portal.spawn")), SoundSource.NEUTRAL, 1, (float) 0.3);
					} else {
						_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("block.end_portal.spawn")), SoundSource.NEUTRAL, 1, (float) 0.3, false);
					}
				}
				world.setBlock(BlockPos.containing(x, y, z), ModIlxModBlocks.UNKNOWNCRYSTALRED.get().defaultBlockState(), 3);
				ModIlxMod.queueServerWork(200, () -> {
					if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModIlxModBlocks.UNKNOWNCRYSTALRED.get()) {
						if (world instanceof Level _level) {
							if (!_level.isClientSide()) {
								_level.playSound(null, BlockPos.containing(x, y, z), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.elder_guardian.curse")), SoundSource.NEUTRAL, 1, (float) 0.4);
							} else {
								_level.playLocalSound(x, y, z, BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("entity.elder_guardian.curse")), SoundSource.NEUTRAL, 1, (float) 0.4, false);
							}
						}
						{
							final Vec3 _center = new Vec3(x, y, z);
							for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(9 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
								if (entityiterator instanceof Player || entityiterator instanceof ServerPlayer) {
									if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
										_entity.addEffect(new MobEffectInstance(ModIlxModMobEffects.TELEKINESIS, 600 * 20, 1));
									{
										Entity _ent = entityiterator;
										double _tx = (world.getLevelData().getRespawnData().pos().getX());
										double _ty = (world.getLevelData().getRespawnData().pos().getY());
										double _tz = (world.getLevelData().getRespawnData().pos().getZ());
										_ent.teleportTo(_tx, _ty, _tz);
										if (_ent instanceof ServerPlayer _serverPlayer)
											_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
									}
									if (world instanceof Level _level) {
										if (!_level.isClientSide()) {
											_level.playSound(null, BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:toom_loud")),
													SoundSource.NEUTRAL, 1, 1);
										} else {
											_level.playLocalSound((entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:toom_loud")), SoundSource.NEUTRAL, 1, 1,
													false);
										}
									}
									if (world instanceof Level _level) {
										if (!_level.isClientSide()) {
											_level.playSound(null, BlockPos.containing(entityiterator.getX(), entityiterator.getY(), entityiterator.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cave2_but_loud")),
													SoundSource.NEUTRAL, 1, 1);
										} else {
											_level.playLocalSound((entityiterator.getX()), (entityiterator.getY()), (entityiterator.getZ()), BuiltInRegistries.SOUND_EVENT.getValue(Identifier.parse("mod_ilx:cave2_but_loud")), SoundSource.NEUTRAL, 1,
													1, false);
										}
									}
								}
							}
						}
						ModIlxMod.queueServerWork(20, () -> {
							if ((world.getBlockState(BlockPos.containing(x, y, z))).getBlock() == ModIlxModBlocks.UNKNOWNCRYSTALRED.get()) {
								world.setBlock(BlockPos.containing(x, y, z), Blocks.COAL_BLOCK.defaultBlockState(), 3);
							}
						});
					}
				});
			}
		});
	}
}