package net.mcreator.modilx.item;

import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;

import net.mcreator.modilx.procedures.AllnotebooksItemIsCraftedsmeltedProcedure;

public class AllnotebooksItem extends Item {
	public AllnotebooksItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.EAT;
	}

	@Override
	public void onCraftedBy(ItemStack itemstack, Player entity) {
		super.onCraftedBy(itemstack, entity);
		AllnotebooksItemIsCraftedsmeltedProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
	}
}