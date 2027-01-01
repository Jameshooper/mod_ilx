package net.mcreator.modilx.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModMenus;
import net.mcreator.modilx.init.ModIlxModItems;

public class Onkills1000Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity.getData(ModIlxModVariables.PLAYER_VARIABLES).kills > 999 && !hasEntityInInventory(entity, new ItemStack(ModIlxModItems.RATTLEBONES.get()))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu) {
				ItemStack _setstack1 = new ItemStack(ModIlxModItems.RATTLEBONES.get()).copy();
				_setstack1.setCount(1);
				_menu.getSlots().get(0).set(_setstack1);
				_player.containerMenu.broadcastChanges();
			}
		}
	}

	private static boolean hasEntityInInventory(Entity entity, ItemStack itemstack) {
		if (entity instanceof Player player)
			return player.getInventory().contains(stack -> !stack.isEmpty() && ItemStack.isSameItem(stack, itemstack));
		return false;
	}
}