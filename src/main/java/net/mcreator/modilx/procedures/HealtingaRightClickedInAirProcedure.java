package net.mcreator.modilx.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModItems;

public class HealtingaRightClickedInAirProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof LivingEntity _entity)
			_entity.setHealth((entity instanceof LivingEntity _livEnt ? _livEnt.getMaxHealth() : -1) + 1);
		if (entity instanceof Player _player) {
			ItemStack _stktoremove = new ItemStack(ModIlxModItems.HEALTINGA.get());
			_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
		}
	}
}