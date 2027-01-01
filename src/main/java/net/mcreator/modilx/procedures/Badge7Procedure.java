package net.mcreator.modilx.procedures;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;

import net.mcreator.modilx.init.ModIlxModMenus;
import net.mcreator.modilx.init.ModIlxModItems;

public class Badge7Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof ServerPlayer _plr0 && _plr0.level() instanceof ServerLevel _serverLevel0 && _plr0.getAdvancements().getOrStartProgress(_serverLevel0.getServer().getAdvancements().get(Identifier.parse("mod_ilx:kills_50"))).isDone()
				&& !hasEntityInInventory(entity, new ItemStack(ModIlxModItems.NOPEEBOOOTS_BOOTS.get()))) {
			if (entity instanceof Player _player && _player.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu) {
				ItemStack _setstack2 = new ItemStack(ModIlxModItems.NOPEEBOOOTS_BOOTS.get()).copy();
				_setstack2.setCount(1);
				_menu.getSlots().get(0).set(_setstack2);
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