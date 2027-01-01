package net.mcreator.modilx.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;

import net.mcreator.modilx.procedures.AntitimiShieldRightClickedInAirProcedure;

public class AntitimiShieldItem extends Item {
	public AntitimiShieldItem(Item.Properties properties) {
		super(properties.rarity(Rarity.UNCOMMON).durability(150));
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.EAT;
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		AntitimiShieldRightClickedInAirProcedure.execute(entity, entity.getItemInHand(hand));
		return ar;
	}
}