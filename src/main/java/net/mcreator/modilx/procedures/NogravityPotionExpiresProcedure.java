package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

public class NogravityPotionExpiresProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.setNoGravity(false);
	}
}