package net.mcreator.modilx.procedures;

import net.minecraft.world.IWorld;
import net.minecraft.potion.EffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.ToxiphobiaPotionEffect;
import net.mcreator.modilx.potion.PyrophobiaPotionEffect;
import net.mcreator.modilx.potion.PharmacophobiaPotionEffect;
import net.mcreator.modilx.potion.OdontophobiaPotionEffect;
import net.mcreator.modilx.potion.GelotophobiaPotionEffect;
import net.mcreator.modilx.potion.ClaustrophobiaPotionEffect;
import net.mcreator.modilx.potion.ArachnophobiaPotionEffect;
import net.mcreator.modilx.potion.AchluophobiaPotionEffect;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;

public class FobiasitemLivingEntityIsHitWithItemProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure FobiasitemLivingEntityIsHitWithItem!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure FobiasitemLivingEntityIsHitWithItem!");
			return;
		}
		if (dependencies.get("itemstack") == null) {
			if (!dependencies.containsKey("itemstack"))
				ModIlxMod.LOGGER.warn("Failed to load dependency itemstack for procedure FobiasitemLivingEntityIsHitWithItem!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		Entity entity = (Entity) dependencies.get("entity");
		ItemStack itemstack = (ItemStack) dependencies.get("itemstack");
		double randomNumberValue = 0;
		if (!world.isRemote()) {
			randomNumberValue = Math.floor(Math.random() * 8);
			if (randomNumberValue == 0) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(ArachnophobiaPotionEffect.potion, (int) 200, (int) 1));
			} else if (randomNumberValue == 1) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(AchluophobiaPotionEffect.potion, (int) 200, (int) 1));
			} else if (randomNumberValue == 2) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(ClaustrophobiaPotionEffect.potion, (int) 300, (int) 1));
			} else if (randomNumberValue == 3) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(OdontophobiaPotionEffect.potion, (int) 200, (int) 1));
			} else if (randomNumberValue == 4) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(GelotophobiaPotionEffect.potion, (int) 200, (int) 1));
			} else if (randomNumberValue == 5) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(PharmacophobiaPotionEffect.potion, (int) 400, (int) 1));
			} else if (randomNumberValue == 6) {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(PyrophobiaPotionEffect.potion, (int) 200, (int) 1));
			} else {
				if (entity instanceof LivingEntity)
					((LivingEntity) entity).addPotionEffect(new EffectInstance(ToxiphobiaPotionEffect.potion, (int) 200, (int) 1));
			}
			(itemstack).shrink((int) 1);
		}
	}
}
