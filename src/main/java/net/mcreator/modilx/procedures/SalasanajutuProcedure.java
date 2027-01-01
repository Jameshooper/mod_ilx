package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

import net.mcreator.modilx.network.ModIlxModVariables;
import net.mcreator.modilx.init.ModIlxModMenus;

public class SalasanajutuProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (((entity instanceof Player _entity0 && _entity0.containerMenu instanceof ModIlxModMenus.MenuAccessor _menu0) ? _menu0.getMenuState(0, "sala_sana", "") : "").equals("4243")) {
			{
				ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
				_vars.credits = entity.getData(ModIlxModVariables.PLAYER_VARIABLES).credits + 10;
				_vars.markSyncDirty();
			}
		} else {
			if (entity instanceof ServerPlayer _player)
				_player.sendSystemMessage(Component.literal("incorrect password!"), false);
			if (entity instanceof Player _player)
				_player.closeContainer();
		}
	}
}