package net.mcreator.modilx.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.World;
import net.minecraft.world.IWorld;
import net.minecraft.potion.EffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.monster.ZombieEntity;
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
import net.mcreator.modilx.item.FobiasitemItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.Map;
import java.util.HashMap;

public class PhopiasitemzombiehitsProcedure {
	@Mod.EventBusSubscriber
	private static class GlobalTrigger {
		@SubscribeEvent
		public static void onEntityAttacked(LivingAttackEvent event) {
			if (event != null && event.getEntity() != null) {
				Entity entity = event.getEntity();
				Entity sourceentity = event.getSource().getTrueSource();
				Entity immediatesourceentity = event.getSource().getImmediateSource();
				double i = entity.getPosX();
				double j = entity.getPosY();
				double k = entity.getPosZ();
				double amount = event.getAmount();
				World world = entity.world;
				Map<String, Object> dependencies = new HashMap<>();
				dependencies.put("x", i);
				dependencies.put("y", j);
				dependencies.put("z", k);
				dependencies.put("amount", amount);
				dependencies.put("world", world);
				dependencies.put("entity", entity);
				dependencies.put("sourceentity", sourceentity);
				dependencies.put("immediatesourceentity", immediatesourceentity);
				dependencies.put("event", event);
				executeProcedure(dependencies);
			}
		}
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure Phopiasitemzombiehits!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Phopiasitemzombiehits!");
			return;
		}
		if (dependencies.get("sourceentity") == null) {
			if (!dependencies.containsKey("sourceentity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency sourceentity for procedure Phopiasitemzombiehits!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		Entity entity = (Entity) dependencies.get("entity");
		Entity sourceentity = (Entity) dependencies.get("sourceentity");
		double randomNumberValue = 0;
		if (sourceentity instanceof ZombieEntity
				&& ((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
						.getItem() == FobiasitemItem.block) {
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
			}
		}
	}
}
