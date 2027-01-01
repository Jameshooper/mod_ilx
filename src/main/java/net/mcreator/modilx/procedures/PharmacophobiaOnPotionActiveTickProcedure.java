package net.mcreator.modilx.procedures;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;

import net.minecraft.world.IWorld;
import net.minecraft.potion.EffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;

import net.mcreator.modilx.potion.PharmacophobiaPotionEffect;
import net.mcreator.modilx.item.MedicationItem;
import net.mcreator.modilx.ModIlxMod;

import java.util.concurrent.atomic.AtomicReference;
import java.util.Map;
import java.util.Collection;

public class PharmacophobiaOnPotionActiveTickProcedure {

	public static void executeProcedure(Map<String, Object> dependencies) {
		if (dependencies.get("world") == null) {
			if (!dependencies.containsKey("world"))
				ModIlxMod.LOGGER.warn("Failed to load dependency world for procedure PharmacophobiaOnPotionActiveTick!");
			return;
		}
		if (dependencies.get("entity") == null) {
			if (!dependencies.containsKey("entity"))
				ModIlxMod.LOGGER.warn("Failed to load dependency entity for procedure PharmacophobiaOnPotionActiveTick!");
			return;
		}
		IWorld world = (IWorld) dependencies.get("world");
		Entity entity = (Entity) dependencies.get("entity");
		boolean has_space = false;
		if (new Object() {
			boolean check(Entity _entity) {
				if (_entity instanceof LivingEntity) {
					Collection<EffectInstance> effects = ((LivingEntity) _entity).getActivePotionEffects();
					for (EffectInstance effect : effects) {
						if (effect.getPotion() == PharmacophobiaPotionEffect.potion)
							return true;
					}
				}
				return false;
			}
		}.check(entity)) {
			if (!world.isRemote()) {
				entity.getPersistentData().putDouble("countermed", (entity.getPersistentData().getDouble("countermed") + 1));
				if (entity.getPersistentData().getDouble("countermed") % 20 == 0) {
					entity.getPersistentData().putDouble("countermed", 0);
					has_space = (false);
					{
						AtomicReference<IItemHandler> _iitemhandlerref = new AtomicReference<>();
						entity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)
								.ifPresent(capability -> _iitemhandlerref.set(capability));
						if (_iitemhandlerref.get() != null) {
							for (int _idx = 0; _idx < _iitemhandlerref.get().getSlots(); _idx++) {
								ItemStack itemstackiterator = _iitemhandlerref.get().getStackInSlot(_idx).copy();
								if (itemstackiterator.getItem() == (ItemStack.EMPTY).getItem()
										|| itemstackiterator.getItem() == MedicationItem.block && (itemstackiterator).getCount() < 64) {
									has_space = (true);
								}
							}
						}
					}
					if (has_space) {
						if (entity instanceof PlayerEntity) {
							ItemStack _setstack = new ItemStack(MedicationItem.block);
							_setstack.setCount((int) 1);
							ItemHandlerHelper.giveItemToPlayer(((PlayerEntity) entity), _setstack);
						}
					}
				}
			}
		}
	}
}
