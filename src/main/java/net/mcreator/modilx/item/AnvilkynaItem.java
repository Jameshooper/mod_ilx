package net.mcreator.modilx.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.AnvilkynaRightClickedInAirProcedure;
import net.mcreator.modilx.procedures.AnvilkynaOnPlayerStoppedUsingProcedure;
import net.mcreator.modilx.procedures.AnvilkynaItemInInventoryTickProcedure;

import javax.annotation.Nullable;

public class AnvilkynaItem extends Item {
	public AnvilkynaItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.EAT;
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		AnvilkynaRightClickedInAirProcedure.execute(entity);
		return ar;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
		super.inventoryTick(itemstack, world, entity, equipmentSlot);
		AnvilkynaItemInInventoryTickProcedure.execute(entity);
	}

	@Override
	public boolean releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
		AnvilkynaOnPlayerStoppedUsingProcedure.execute(entity);
		return super.releaseUsing(itemstack, world, entity, time);
	}
}