package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class MagicmirrorMakeItemGlowProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure MagicmirrorMakeItemGlow!");
			return false;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		return itemstack.getOrCreateTag().getDouble("cooldownbymirror2") <= 0;
	}
}
