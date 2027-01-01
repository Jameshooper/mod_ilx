package net.mcreator.modilx.item;

import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

public class UnknowncrystalitemItem extends Item {
	public UnknowncrystalitemItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.EAT;
	}

	@Override
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}