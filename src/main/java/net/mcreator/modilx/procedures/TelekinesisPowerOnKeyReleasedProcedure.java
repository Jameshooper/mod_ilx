package net.mcreator.modilx.procedures;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.TelekinesisOnPotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class TelekinesisPowerOnKeyReleasedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure TelekinesisPowerOnKeyReleased!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		if (entity instanceof LivingEntity) {
			((LivingEntity) entity).removePotionEffect(TelekinesisOnPotionEffect.potion);
		}
	}
}
