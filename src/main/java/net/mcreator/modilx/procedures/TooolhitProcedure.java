package net.mcreator.modilx.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.component.DataComponents;

public class TooolhitProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if ((itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getStringOr("direction", "")).equals("x")) {
			entity.setDeltaMovement(new Vec3(3, 0.7, 0));
		} else if ((itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getStringOr("direction", "")).equals("z")) {
			entity.setDeltaMovement(new Vec3(0, 0.7, 3));
		} else if ((itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getStringOr("direction", "")).equals("x_neg")) {
			entity.setDeltaMovement(new Vec3((-3), 0.7, 0));
		} else {
			entity.setDeltaMovement(new Vec3(0, 0.7, (-3)));
		}
	}
}