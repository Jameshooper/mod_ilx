package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.core.BlockPos;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.ModIlxMod;

import java.util.Comparator;

public class MoreplayersProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (world.getBiome(BlockPos.containing(x, y, z)).is(Identifier.parse("mod_ilx:slaproyalebiome"))) {
			if (ModIlxModVariables.WorldVariables.get(world).entititiesalive <= 1) {
				for (int _i1 = 0; _i1 < (int) (ModIlxModVariables.WorldVariables.get(world).entititiesalive - 1); _i1++) {
					SpawnrandomentityProcedure.execute(world, Math.random() * 40 - 20, 150, Math.random() * 40 - 20);
				}
				ModIlxMod.queueServerWork(1, () -> {
					{
						final Vec3 _center = new Vec3(50, 150, 50);
						for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(500 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
							if (!(entityiterator instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(ModIlxModMobEffects.SLAPROYALEIN))) {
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
					}
				});
			}
		}
	}
}