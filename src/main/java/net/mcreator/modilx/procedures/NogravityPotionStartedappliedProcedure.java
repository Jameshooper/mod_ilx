package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

public class NogravityPotionStartedappliedProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.setNoGravity(true);
	}
}