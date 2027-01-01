package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class MinibankItemInInventoryTickProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure MinibankItemInInventoryTick!");
			return false;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		if (Math.random() < 0.01) {
			itemstack.getOrCreateTag().putBoolean("lolcool", (true));
		}
		return itemstack.getOrCreateTag().getBoolean("lolcool");
	}
}
