package net.mcreator.modilx.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;

import net.minecraft.world.IWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.item.MobcloneritemItem;
import net.mcreator.modilx.item.AnimalcloneritemItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.Random;
import java.util.Map;
import java.util.HashMap;

public class AnimalclonerabilityProcedure {
	@Mod.EventBusSubscriber
	private static class GlobalTrigger {
		@SubscribeEvent
		public static void onRightClickEntity(PlayerInteractEvent.EntityInteract event) {
			Entity entity = event.getTarget();
			PlayerEntity sourceentity = event.getPlayer();
			if (event.getHand() != sourceentity.getActiveHand()) {
				return;
			}
			double i = event.getPos().getX();
			double j = event.getPos().getY();
			double k = event.getPos().getZ();
			IWorld world = event.getWorld();
			Map<String, Object> dependencies = new HashMap<>();
			dependencies.put("x", i);
			dependencies.put("y", j);
			dependencies.put("z", k);
			dependencies.put("world", world);
			dependencies.put("entity", entity);
			dependencies.put("sourceentity", sourceentity);
			dependencies.put("event", event);
			executeProcedure(dependencies);
		}
	}

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure Animalclonerability!");
			return;
		}
		if (dependencies.get("sourceentity") == null) {
			if (!dependencies.containsKey("sourceentity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency sourceentity for procedure Animalclonerability!");
			return;
		}
		Entity entity = (Entity) dependencies.get("entity");
		Entity sourceentity = (Entity) dependencies.get("sourceentity");
		if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
				.getItem() == AnimalcloneritemItem.block) {
			if (!(entity instanceof PlayerEntity || entity instanceof ServerPlayerEntity)) {
				if (entity instanceof AnimalEntity) {
					{
						ItemStack _ist = ((sourceentity instanceof LivingEntity)
								? ((LivingEntity) sourceentity).getHeldItemMainhand()
								: ItemStack.EMPTY);
						if (_ist.attemptDamageItem((int) 1, new Random(), null)) {
							_ist.shrink(1);
							_ist.setDamage(0);
						}
					}
					if (entity != null && !entity.world.isRemote && !(entity instanceof net.minecraft.entity.player.PlayerEntity)) {
						net.minecraft.entity.Entity clone = entity.getType().create(entity.world);
						if (clone != null) {
							net.minecraft.nbt.CompoundNBT nbt = new net.minecraft.nbt.CompoundNBT();
							entity.writeWithoutTypeId(nbt);
							nbt.remove("UUID");
							clone.read(nbt);
							clone.setPositionAndRotation(entity.getPosX() + 1, entity.getPosY(), entity.getPosZ(), entity.rotationYaw,
									entity.rotationPitch);
							entity.world.addEntity(clone);
						}
					}
				}
			}
		} else if (((sourceentity instanceof LivingEntity) ? ((LivingEntity) sourceentity).getHeldItemMainhand() : ItemStack.EMPTY)
				.getItem() == MobcloneritemItem.block) {
			if (!(entity instanceof PlayerEntity || entity instanceof ServerPlayerEntity)) {
				if (entity instanceof MobEntity) {
					{
						ItemStack _ist = ((sourceentity instanceof LivingEntity)
								? ((LivingEntity) sourceentity).getHeldItemMainhand()
								: ItemStack.EMPTY);
						if (_ist.attemptDamageItem((int) 1, new Random(), null)) {
							_ist.shrink(1);
							_ist.setDamage(0);
						}
					}
					if (entity != null && !entity.world.isRemote && !(entity instanceof net.minecraft.entity.player.PlayerEntity)) {
						net.minecraft.entity.Entity clone = entity.getType().create(entity.world);
						if (clone != null) {
							net.minecraft.nbt.CompoundNBT nbt = new net.minecraft.nbt.CompoundNBT();
							entity.writeWithoutTypeId(nbt);
							nbt.remove("UUID");
							clone.read(nbt);
							clone.setPositionAndRotation(entity.getPosX() + 1, entity.getPosY(), entity.getPosZ(), entity.rotationYaw,
									entity.rotationPitch);
							entity.world.addEntity(clone);
						}
					}
				}
			}
		}
	}
}
