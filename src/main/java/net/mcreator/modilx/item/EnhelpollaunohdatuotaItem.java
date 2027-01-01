package net.mcreator.modilx.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.modilx.procedures.EnhelpollaunohdatuotaOnPlayerStoppedUsingProcedure;
import net.mcreator.modilx.procedures.EnhelpollaunohdatuotaItemInHandTickProcedure;

import javax.annotation.Nullable;

public class EnhelpollaunohdatuotaItem extends Item {
	public EnhelpollaunohdatuotaItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public ItemUseAnimation getUseAnimation(ItemStack itemstack) {
		return ItemUseAnimation.EAT;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
		super.inventoryTick(itemstack, world, entity, equipmentSlot);
		if (equipmentSlot == EquipmentSlot.MAINHAND)
			EnhelpollaunohdatuotaItemInHandTickProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, itemstack);
	}

	@Override
	public boolean onDroppedByPlayer(ItemStack itemstack, Player entity) {
		EnhelpollaunohdatuotaOnPlayerStoppedUsingProcedure.execute(itemstack);
		return true;
	}

	@Override
	public boolean releaseUsing(ItemStack itemstack, Level world, LivingEntity entity, int time) {
		EnhelpollaunohdatuotaOnPlayerStoppedUsingProcedure.execute(itemstack);
		return super.releaseUsing(itemstack, world, entity, time);
	}
}