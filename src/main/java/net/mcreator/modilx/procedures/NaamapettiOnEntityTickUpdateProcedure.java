package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import net.mcreator.modilx.entity.PalloEntity;

import java.util.Comparator;

public class NaamapettiOnEntityTickUpdateProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (Math.random() < 0.001 && !(entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(MobEffects.HUNGER))) {
			if ((findEntityInWorldRange(world, Player.class, x, y, z, 15)) instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("petti nalka"), false);
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.HUNGER, 9000, 1, false, false));
		}
		if (Math.random() < 0.01 && entity instanceof LivingEntity _livEnt4 && _livEnt4.hasEffect(MobEffects.HUNGER)) {
			if ((findEntityInWorldRange(world, Player.class, x, y, z, 15)) instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("petti nalka"), false);
		}
		if (Math.random() < 0.001 && !(!world.getEntitiesOfClass(PalloEntity.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(15 / 2d), e -> true).isEmpty())) {
			if ((findEntityInWorldRange(world, Player.class, x, y, z, 15)) instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("petti tahtoo leikkii"), false);
		}
	}

	private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
		return (Entity) world.getEntitiesOfClass(clazz, AABB.ofSize(new Vec3(x, y, z), range, range, range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
	}
}