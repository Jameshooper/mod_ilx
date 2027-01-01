package net.mcreator.modilx.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModMenus;
import net.mcreator.modilx.init.ModIlxModItems;
import net.mcreator.modilx.init.ModIlxModBlocks;

public class KaupajutuProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (hasEntityInInventory(entity, new ItemStack(ModIlxModItems.RAHA_1000.get()))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu) {
				ItemStack _setstack1 = new ItemStack(ModIlxModBlocks.SUOJELUBLOCK.get()).copy();
				_setstack1.setCount(1);
				_menu.getSlots().get(4).set(_setstack1);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(ModIlxModItems.RAHA_1000.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
			}
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}