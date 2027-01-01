package net.mcreator.modilx.item;

import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;

import net.mcreator.modilx.procedures.Raha1000000ItemIsCraftedsmeltedProcedure;

public class Raha1000000Item extends Item {
	public Raha1000000Item(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.EAT;
	}

	@Override
	public void onCraftedBy(ItemStack itemstack, Player entity) {
		super.onCraftedBy(itemstack, entity);
		Raha1000000ItemIsCraftedsmeltedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
	}
}