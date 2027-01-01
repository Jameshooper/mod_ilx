package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.item.LeegoItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class LegoifProcedure {

	public static boolean executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Legoif!");
			return false;
		}
		Entity entity = (Entity) dependencies.get("entity");
		boolean leego = false;
		return ((entity instanceof LivingEntity) ? ((LivingEntity) entity).getHeldItemMainhand() : ItemStack.EMPTY).getItem() == LeegoItem.block;
	}
}
