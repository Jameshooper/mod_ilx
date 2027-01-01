package net.mcreator.modilx.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModItems;

public class SilmavaateRightClickedInAirProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _living) {
			_living.setItemSlot(EquipmentSlot.HEAD, new ItemStack(ModIlxModItems.SILMAVAATE.get()));
		}
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = new ItemStack(ModIlxModItems.SILMAVAATE.get());
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
		}
	}
}