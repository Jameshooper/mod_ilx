package net.mcreator.modilx.procedures;

import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.IcefeetPotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.Collection;

public class IcefeetPotionStartedappliedProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure IcefeetPotionStartedapplied!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		double slip = 0;
		boolean speed = false;
		slip = (new Object() {
			int check(Entity _entity) {
				if (_entity instanceof LivingEntity) {
					Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
					for (EffectInstance effect : effects) {
						if (effect.getPotion() == IcefeetPotionEffect.potion)
							return effect.getAmplifier();
					}
				}
				return 0;
			}
		}.check(entity));
		if (entity.getMotion().getZ() > 0) {
			if (entity.getMotion().getX() > 0) {
				if (entity.getMotion().getZ() < 30) {
					if (entity.getMotion().getX() < 30) {
						entity.setMotion((entity.getMotion().getX() + slip), 0, (entity.getMotion().getZ() + slip));
					}
				}
			}
		}
	}
}
