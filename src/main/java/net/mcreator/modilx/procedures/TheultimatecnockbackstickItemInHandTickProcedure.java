package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.enchantment.EnchantmentHelper;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class TheultimatecnockbackstickItemInHandTickProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure TheultimatecnockbackstickItemInHandTick!");
			return;
		}
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		if (!(EnchantmentHelper.getEnchantmentLevel(Enchantments.KNOCKBACK, itemstack) != 0)) {
			(itemstack).addEnchantment(Enchantments.KNOCKBACK, (int) 100);
		}
	}
}
