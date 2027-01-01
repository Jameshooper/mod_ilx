package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.AnvilrainPotionEffect;
import net.mcreator.modilx.item.AnvilkynaItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class AnvilkynaItemInInventoryTickProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure AnvilkynaItemInInventoryTick!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		if ((((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemMainhand() : ItemStack.EMPTY)
				.getItem() == AnvilkynaItem.block) == false) {
			if (entity instanceof LivingEntity) {
				((LivingEntity) entity).removePotionEffect(AnvilrainPotionEffect.potion);
			}
		}
	}
}
