package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.util.Prediction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import net.mcreator.modilx.init.ModIlxModItems;

import java.util.Comparator;

public class NaamapettiRightClickedOnEntityProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (!world.getEntitiesOfClass(Player.class, new AABB(Vec3.ZERO, Vec3.ZERO).move(new Vec3(x, y, z)).inflate(15 / 2d), e -> true).isEmpty() && entity instanceof LivingEntity _livEnt1 && _livEnt1.hasEffect(MobEffects.HUNGER)
				&& ((findEntityInWorldRange(world, Player.class, x, y, z, 15)) instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == ModIlxModItems.NAAMARUOKAAUKI.get()) {
			if ((findEntityInWorldRange(world, Player.class, x, y, z, 15)) instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(ModIlxModItems.NAAMANRUOKA.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
			}
			if ((findEntityInWorldRange(world, Player.class, x, y, z, 15)) instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.ROSKA.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
			if (Math.random() < 0.3) {
				if (entity instanceof LivingEntity _entity)
					_entity.removeEffect(MobEffects.HUNGER);
			} else {
				if ((findEntityInWorldRange(world, Player.class, x, y, z, 15)) instanceof ServerPlayer _player)
					_player.sendSystemMessage(Component.literal("petti yha nalka"), false);
			}
		}
	}

	private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
		return (Entity) world.getEntitiesOfClass(clazz, AABB.ofSize(new Vec3(x, y, z), range, range, range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
	}
}