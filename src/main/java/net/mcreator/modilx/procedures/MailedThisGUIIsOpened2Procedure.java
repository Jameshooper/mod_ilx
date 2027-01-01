package net.mcreator.modilx.procedures;

import net.minecraft.world.entity.Entity;

public class MailedThisGUIIsOpened2Procedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		entity.getPersistentData().putBoolean("mailedd", true);
	}
}