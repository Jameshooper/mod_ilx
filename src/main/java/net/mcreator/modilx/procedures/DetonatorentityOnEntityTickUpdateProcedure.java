package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModMobEffects;

import java.util.Comparator;
import java.util.ArrayList;

public class DetonatorentityOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() < 0.001) {
			{
				final Vec3 _center = new Vec3(x, y, z);
				for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(450 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
					if (entityiterator instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.YOURGONNAEXPLODE)) {
						if ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.YOURGONNAEXPLODE) ? _livEnt.getEffect(ModIlxModMobEffects.YOURGONNAEXPLODE).getAmplifier() : 0) == 1) {
							if (!(entityiterator instanceof Player)) {
								if (world instanceof Level _level && !_level.isClientSide())
									_level.explode(null, (entityiterator.getX() - (Math.random() * 2 - 1)), (entityiterator.getY() - (Math.random() * 2 - 1)), (entityiterator.getZ() - (Math.random() * 2 - 1)), (float) (1 + Math.random() * 2),
											Level.ExplosionInteraction.NONE);
								entityiterator.setDeltaMovement(new Vec3((Math.random() * 4 - 2), 0.7, (Math.random() * 4 - 2)));
								if (entityiterator instanceof LivingEntity _entity)
									_entity.removeEffect(ModIlxModMobEffects.YOURGONNAEXPLODE);
							}
						}
					}
				}
			}
			for (Entity entityiterator : new ArrayList<>(world.players())) {
				if (entityiterator instanceof LivingEntity _livEnt10 && _livEnt10.hasEffect(ModIlxModMobEffects.YOURGONNAEXPLODE)) {
					if ((entityiterator instanceof LivingEntity _livEnt && _livEnt.hasEffect(ModIlxModMobEffects.YOURGONNAEXPLODE) ? _livEnt.getEffect(ModIlxModMobEffects.YOURGONNAEXPLODE).getAmplifier() : 0) == 1) {
						if (world instanceof Level _level && !_level.isClientSide())
							_level.explode(null, (entityiterator.getX() - (Math.random() * 2 - 1)), (entityiterator.getY() - (Math.random() * 2 - 1)), (entityiterator.getZ() - (Math.random() * 2 - 1)), (float) (1 + Math.random() * 2),
									Level.ExplosionInteraction.NONE);
						entityiterator.setDeltaMovement(new Vec3((Math.random() * 4 - 2), 0.7, (Math.random() * 4 - 2)));
						if (entityiterator instanceof LivingEntity _entity)
							_entity.removeEffect(ModIlxModMobEffects.YOURGONNAEXPLODE);
					}
				}
			}
		}
	}
}