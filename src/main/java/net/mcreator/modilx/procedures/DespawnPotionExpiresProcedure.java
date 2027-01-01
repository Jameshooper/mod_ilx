package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

public class DespawnPotionExpiresProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (!entity.level().isClientSide())
			entity.discard();
	}
}