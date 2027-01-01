package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

public class Gem3OnInitialEntitySpawnProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (Math.random() < 0.4) {
			if (!entity.level().isClientSide())
				entity.discard();
		}
	}
}