package net.mcreator.modilx.procedures;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.Collections;

public class AnchormasteryLivingEntityIsHitWithToolProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure AnchormasteryLivingEntityIsHitWithTool!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure AnchormasteryLivingEntityIsHitWithTool!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		double dx = 0;
		double dy = 0;
		double dz = 0;
		if (itemstack.getOrCreateTag().getBoolean("flingSet")) {
			{
				Entity _ent = entity;
				_ent.setPositionAndUpdate((itemstack.getOrCreateTag().getDouble("flingX")), (itemstack.getOrCreateTag().getDouble("flingY")),
						(itemstack.getOrCreateTag().getDouble("flingZ")));
				if (_ent instanceof ServerPlayerEntity) {
					((ServerPlayerEntity) _ent).connection.setPlayerLocation((itemstack.getOrCreateTag().getDouble("flingX")),
							(itemstack.getOrCreateTag().getDouble("flingY")), (itemstack.getOrCreateTag().getDouble("flingZ")), _ent.rotationYaw,
							_ent.rotationPitch, Collections.emptySet());
				}
			}
		}
	}
}
