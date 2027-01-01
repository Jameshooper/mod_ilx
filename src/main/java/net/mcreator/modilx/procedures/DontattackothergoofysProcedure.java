package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.entity.GoofyhelperEntity;

public class DontattackothergoofysProcedure {
	public static boolean execute(Entity entity) {
		if (entity == null)
			return false;
		return !(entity instanceof GoofyhelperEntity);
	}
}