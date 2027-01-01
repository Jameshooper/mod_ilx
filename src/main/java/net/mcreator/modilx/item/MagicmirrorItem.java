package net.mcreator.modilx.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.MagicmirrorRightClickedInAirProcedure;
import net.mcreator.modilx.procedures.MagicmirrorMakeItemGlowProcedure;
import net.mcreator.modilx.procedures.MagicmirrorItemIsCraftedsmeltedProcedure;
import net.mcreator.modilx.procedures.MagicmirrorItemInInventoryTickProcedure;

import javax.annotation.Nullable;

public class MagicmirrorItem extends Item {
	public MagicmirrorItem(Item.Properties properties) {
		super(properties.stacksTo(1));
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.EAT;
	}

	@Override
	public boolean isFoil(ItemStack itemstack) {
		return MagicmirrorMakeItemGlowProcedure.execute(itemstack);
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		MagicmirrorRightClickedInAirProcedure.execute(entity, entity.getItemInHand(hand));
		return ar;
	}

	@Override
	public void onCraftedBy(ItemStack itemstack, Player entity) {
		super.onCraftedBy(itemstack, entity);
		MagicmirrorItemIsCraftedsmeltedProcedure.execute(itemstack);
	}

	@Override
	public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
		super.inventoryTick(itemstack, world, entity, equipmentSlot);
		MagicmirrorItemInInventoryTickProcedure.execute(itemstack);
	}
}