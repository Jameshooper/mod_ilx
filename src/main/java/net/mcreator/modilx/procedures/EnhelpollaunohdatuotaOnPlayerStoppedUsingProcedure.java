package net.mcreator.modilx.procedures;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.component.DataComponents;

public class EnhelpollaunohdatuotaOnPlayerStoppedUsingProcedure {
	public static void execute(ItemStack itemstack) {
		{
			final String _tagName = "madsound";
			final boolean _tagValue = false;
			CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putBoolean(_tagName, _tagValue));
		}
	}
}