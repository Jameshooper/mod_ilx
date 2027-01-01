package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class TooolhitProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Tooolhit!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure Tooolhit!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		if ((itemstack.getOrCreateTag().getString("direction")).equals("x")) {
			entity.setMotion(3, 0.7, 0);
		} else if ((itemstack.getOrCreateTag().getString("direction")).equals("z")) {
			entity.setMotion(0, 0.7, 3);
		} else if ((itemstack.getOrCreateTag().getString("direction")).equals("x_neg")) {
			entity.setMotion((-3), 0.7, 0);
		} else {
			entity.setMotion(0, 0.7, (-3));
		}
	}
}
