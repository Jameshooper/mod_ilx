package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class MagicmirrorItemInInventoryTickProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure MagicmirrorItemInInventoryTick!");
			return;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		if (itemstack.getOrCreateTag().getDouble("cooldownbymirror2") > 0) {
			itemstack.getOrCreateTag().putDouble("cooldownbymirror2", (itemstack.getOrCreateTag().getDouble("cooldownbymirror2") - 1));
		}
	}
}
