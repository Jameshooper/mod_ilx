package net.mcreator.modilx.procedures;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;
import net.minecraft.core.component.DataComponents;

import net.mcreator.modilx.init.ModIlxModItems;

public class MinibankRightClickedInAirProcedure {
	public static void execute(Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		if (itemstack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getBooleanOr("lolcool", false)) {
			{
				final String _tagName = "lolcool";
				final boolean _tagValue = false;
				CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putBoolean(_tagName, _tagValue));
			}
			if (entity instanceof Player _player) {
				ItemStack _setstack = new ItemStack(ModIlxModItems.RAHA_100.get()).copy();
				_setstack.setCount(1);
				_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
			}
		}
	}
}