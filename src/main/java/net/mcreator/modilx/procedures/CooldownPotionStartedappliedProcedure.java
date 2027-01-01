package net.mcreator.modilx.procedures;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.CooldownPotionEffect;
import net.mcreator.modilx.ModIlxModVariables;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class CooldownPotionStartedappliedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure CooldownPotionStartedapplied!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		if ((entity.getCapability(ModIlxModVariables.PLAYER_VARIABLES_CAPABILITY, null)
				.orElse(new ModIlxModVariables.PlayerVariables())).nocooldownn) {
			if (entity instanceof LivingEntity) {
				((LivingEntity) entity).removePotionEffect(CooldownPotionEffect.potion);
			}
		}
	}
}
