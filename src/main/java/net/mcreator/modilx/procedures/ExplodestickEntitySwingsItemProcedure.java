package net.mcreator.modilx.procedures;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.item.NotforItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.Random;
import java.util.Map;

public class ExplodestickEntitySwingsItemProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure ExplodestickEntitySwingsItem!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		if (entity instanceof LivingEntity) {
			LivingEntity _ent = (LivingEntity) entity;
			if (!_ent.world.isRemote()) {
				NotforItem.shoot(_ent.world, _ent, new Random(), 9, 5, 5);
			}
		}
	}
}
