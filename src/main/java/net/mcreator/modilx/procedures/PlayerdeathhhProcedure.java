package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.network.ModIlxModVariables;

import javax.annotation.Nullable;

@EventBusSubscriber
public class PlayerdeathhhProcedure {
	@SubscribeEvent
	public static void onPlayerRespawned(PlayerEvent.PlayerRespawnEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		{
			ModIlxModVariables.PlayerVariables _vars = entity.getData(ModIlxModVariables.PLAYER_VARIABLES);
			_vars.deaths = entity.getData(ModIlxModVariables.PLAYER_VARIABLES).deaths + 1;
			_vars.markSyncDirty();
		}
	}
}