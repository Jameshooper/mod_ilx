package net.mcreator.modilx.procedures;

import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.core.component.DataComponents;

public class WorldEditAxeYesRightClickedOnBlockProcedure {
	public static void execute(double x, double y, double z, Entity entity, ItemStack itemstack) {
		if (entity == null)
			return;
		double X_pos_var = 0;
		double Y_pos_var = 0;
		double Z_pos_var = 0;
		X_pos_var = x;
		Y_pos_var = y;
		Z_pos_var = z;
		if (entity instanceof ServerPlayer _player)
			_player.sendSystemMessage(
					Component.literal(("Area set to" + new java.text.DecimalFormat("##.##").format(X_pos_var) + " " + new java.text.DecimalFormat("##.##").format(Y_pos_var) + " " + new java.text.DecimalFormat("##.##").format(Z_pos_var))), false);
		{
			final String _tagName = "X_pos_set";
			final double _tagValue = X_pos_var;
			CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
		}
		{
			final String _tagName = "Y_pos_set";
			final double _tagValue = Y_pos_var;
			CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
		}
		{
			final String _tagName = "Z_pos_set";
			final double _tagValue = Z_pos_var;
			CustomData.update(DataComponents.CUSTOM_DATA, itemstack, tag -> tag.putDouble(_tagName, _tagValue));
		}
	}
}