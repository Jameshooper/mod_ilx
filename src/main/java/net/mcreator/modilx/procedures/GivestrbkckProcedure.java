package net.mcreator.modilx.procedures;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;

public class GivestrbkckProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Player _player) {
			ItemStack _setstack = new ItemStack(Blocks.STRUCTURE_BLOCK).copy();
			_setstack.setCount(1);
			_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
		}
	}
}