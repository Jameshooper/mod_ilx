package net.mcreator.modilx.procedures;

import net.minecraft.util.DamageSource;
import net.minecraft.potion.EffectInstance;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.ImmunetomegarockPotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.Collection;

public class MegarockblockEntityWalksOnTheBlockProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure MegarockblockEntityWalksOnTheBlock!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		if (!(new Object() {
			boolean check(Entity _entity) {
				if (_entity instanceof LivingEntity) {
					Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
					for (EffectInstance effect : effects) {
						if (effect.getPotion() == ImmunetomegarockPotionEffect.potion)
							return true;
					}
				}
				return false;
			}
		}.check(entity))) {
			entity.attackEntityFrom(DamageSource.OUT_OF_WORLD, (float) 99999);
		}
	}
}
