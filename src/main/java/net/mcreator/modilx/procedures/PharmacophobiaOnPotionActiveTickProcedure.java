package net.mcreator.modilx.procedures;

import net.neoforged.neoforge.transfer.item.ItemUtil;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.capabilities.Capabilities;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Prediction;

import net.mcreator.modilx.init.ModIlxModMobEffects;
import net.mcreator.modilx.init.ModIlxModItems;

public class PharmacophobiaOnPotionActiveTickProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		boolean has_space = false;
		if (entity instanceof LivingEntity _livEnt0 && _livEnt0.hasEffect(ModIlxModMobEffects.PHARMACOPHOBIA)) {
			if (!world.isClientSide()) {
				entity.getPersistentData().putDouble("countermed", (entity.getPersistentData().getDoubleOr("countermed", 0) + 1));
				if (entity.getPersistentData().getDoubleOr("countermed", 0) % 20 == 0) {
					entity.getPersistentData().putDouble("countermed", 0);
					has_space = false;
					if (entity.getCapability(Capabilities.Item.ENTITY, null) instanceof ResourceHandler<ItemResource> _resourceHandlerIter) {
						for (int _idx = 0; _idx < _resourceHandlerIter.size(); _idx++) {
							ItemStack itemstackiterator = ItemUtil.getStack(_resourceHandlerIter, _idx);
							if (itemstackiterator.getItem() == ItemStack.EMPTY.getItem() || itemstackiterator.getItem() == ModIlxModItems.MEDICATION.get() && itemstackiterator.getCount() < 64) {
								has_space = true;
							}
						}
					}
					if (has_space) {
						if (entity instanceof Player _player) {
							ItemStack _setstack = new ItemStack(ModIlxModItems.MEDICATION.get()).copy();
							_setstack.setCount(1);
							_player.getInventory().placeItemBackInInventory(_setstack, Prediction.SERVER_ONLY);
						}
					}
				}
			}
		}
	}
}