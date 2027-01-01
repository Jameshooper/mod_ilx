package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.entity.BubbleEntity;

import java.util.Comparator;

public class BubbleOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		{
			final Vec3 _center = new Vec3(x, y, z);
			for (Entity entityiterator : world.getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(2 / 2d), e -> true).stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center))).toList()) {
				if (!((entityiterator instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.BUBBLECAPTURE.get() && entityiterator instanceof BubbleEntity
						|| entityiterator instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(ModIlxModMobEffects.UNOREVERSEPOTION))) {
					{
						Entity _ent = entityiterator;
						double _tx = (entity.getX());
						double _ty = (entity.getY());
						double _tz = (entity.getZ());
						_ent.teleportTo(_tx, _ty, _tz);
						if (_ent instanceof ServerPlayer _serverPlayer)
							_serverPlayer.connection.teleport(_tx, _ty, _tz, _ent.getYRot(), _ent.getXRot());
					}
				}
			}
		}
	}
}