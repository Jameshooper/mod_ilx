package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;

public class VesimelooniEntityIsHurtProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if ((entity instanceof Mob _mobEnt ? (Entity) _mobEnt.getTarget() : null) instanceof ServerPlayer _player)
			_player.sendSystemMessage(Component.literal("ei kannattanu hy\uFFFDk\uFFFDt\uFFFD"), false);
	}
}