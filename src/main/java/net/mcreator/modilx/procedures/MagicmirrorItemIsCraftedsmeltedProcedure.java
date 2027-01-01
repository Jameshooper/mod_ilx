package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class MagicmirrorItemIsCraftedsmeltedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure MagicmirrorItemIsCraftedsmelted!");
			return;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		itemstack.getOrCreateTag().putDouble("cooldownbymirror2", 0);
	}
}
