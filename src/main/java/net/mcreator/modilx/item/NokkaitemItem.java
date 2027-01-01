package net.mcreator.modilx.item;

import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.Entity;

import net.mcreator.modilx.procedures.NokkaitemMakeItemGlowProcedure;
import net.mcreator.modilx.ModIlxMod;

public class NokkaitemItem extends Item {
	public NokkaitemItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.EAT;
	}

	@Override
	public boolean isFoil(ItemStack itemstack) {
		Entity entity = ModIlxMod.clientPlayer();
		return NokkaitemMakeItemGlowProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
	}
}