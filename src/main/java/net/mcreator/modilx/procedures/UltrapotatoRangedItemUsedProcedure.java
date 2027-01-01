package net.mcreator.modilx.procedures;

import net.minecraft.util.text.StringTextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class UltrapotatoRangedItemUsedProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure UltrapotatoRangedItemUsed!");
			return false;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure UltrapotatoRangedItemUsed!");
			return false;
		}
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		if (itemstack.getOrCreateTag().getDouble("potatoes") > 0) {
			itemstack.getOrCreateTag().putDouble("potatoes", (itemstack.getOrCreateTag().getDouble("potatoes") - 1));
		}
		if (entity instanceof PlayerEntity && !entity.world.isRemote()) {
			((PlayerEntity) entity).sendStatusMessage(new StringTextComponent(
					("potatoes " + new java.text.DecimalFormat("##.##").format(itemstack.getOrCreateTag().getDouble("potatoes")))), (true));
		}
		return itemstack.getOrCreateTag().getDouble("potatoes") > 0;
	}
}
