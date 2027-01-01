package net.mcreator.modilx.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.init.ModIlxModMenus;
import net.mcreator.modilx.init.ModIlxModItems;

public class Elektroproko3Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (hasEntityInInventory(entity, new ItemStack(ModIlxModItems.RAHA_10000.get())) && getAmountInGUISlot(entity, 2) < 64) {
			if (entity instanceof Player _player && _player.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu) {
				ItemStack _setstack3 = new ItemStack(ModIlxModItems.SINITNT.get()).copy();
				_setstack3.setCount(getAmountInGUISlot(entity, 2) + 1);
				_menu.getSlots().get(2).set(_setstack3);
				_player.containerMenu.broadcastChanges();
			}
			if (entity instanceof Player _player) {
				ItemStack _stktoremove = new ItemStack(ModIlxModItems.RAHA_10000.get());
				_player.getInventory().clearOrCountMatchingItems(p -> _stktoremove.getItem() == p.getItem(), false, 1, _player.inventoryMenu.getCraftSlots());
			}
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}

	private static int getAmountInGUISlot(Entity entity, int sltid) {
		if (entity instanceof Player player && player.containerMenu instanceof ModIlxModMenus.MenuAccessor menuAccessor) {
			ItemStack stack = menuAccessor.getSlots().get(sltid).getItem();
			if (stack != null)
				return stack.getCount();
		}
		return 0;
	}
}