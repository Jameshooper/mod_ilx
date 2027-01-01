package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;

import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.entity.MuurkanutEntity;

import java.util.Comparator;

public class MuurkanutRightClickedOnEntityProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z) {
		if (((findEntityInWorldRange(world, Player.class, x, y, z, 4)) instanceof LivingEntity _livEnt ? _livEnt.getMainHandItem() : ItemStack.EMPTY).getItem() == Blocks.AIR.asItem()) {
			if (!(findEntityInWorldRange(world, MuurkanutEntity.class, x, y, z, 4)).level().isClientSide())
				(findEntityInWorldRange(world, MuurkanutEntity.class, x, y, z, 4)).discard();
			if ((findEntityInWorldRange(world, Player.class, x, y, z, 4)) instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.MURKKKK.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
		}
	}

	private static Entity findEntityInWorldRange(LevelAccessor world, Class<? extends Entity> clazz, double x, double y, double z, double range) {
		return (Entity) world.getEntitiesOfClass(clazz, AABB.ofSize(new Vec3(x, y, z), range, range, range), e -> true).stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(x, y, z))).findFirst().orElse(null);
	}
}