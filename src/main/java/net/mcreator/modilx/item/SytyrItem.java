package net.mcreator.modilx.item;

import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.procedures.SytyrLeggingsTickEventProcedure;
import net.mcreator.modilx.procedures.SytyrHelmetTickEventProcedure;
import net.mcreator.modilx.procedures.SytyrBootsTickEventProcedure;
import net.mcreator.modilx.procedures.SytyrBodyTickEventProcedure;

import javax.annotation.Nullable;

import java.util.Map;

public abstract class SytyrItem extends Item {
	public static ArmorMaterial ARMOR_MATERIAL = new ArmorMaterial(300, Map.of(ArmorType.BOOTS, 12, ArmorType.LEGGINGS, 14, ArmorType.CHESTPLATE, 15, ArmorType.HELMET, 12, ArmorType.BODY, 15), 25,
			DeferredHolder.create(Registries.SOUND_EVENT, Identifier.parse("item.armor.equip_diamond")), 7f, 0.1f, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:sytyr_repair_items")),
			ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.parse("mod_ilx:sytyr")));

	private SytyrItem(Item.Properties properties) {
		super(properties);
	}

	public static class Helmet extends SytyrItem {
		public Helmet(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.HELMET));
		}

		@Override
		public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
			super.inventoryTick(itemstack, world, entity, equipmentSlot);
			if (entity instanceof Player player && (equipmentSlot != null && equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR)) {
				SytyrHelmetTickEventProcedure.execute(entity);
			}
		}
	}

	public static class Chestplate extends SytyrItem {
		public Chestplate(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.CHESTPLATE));
		}

		@Override
		public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
			super.inventoryTick(itemstack, world, entity, equipmentSlot);
			if (entity instanceof Player player && (equipmentSlot != null && equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR)) {
				SytyrBodyTickEventProcedure.execute(entity);
			}
		}
	}

	public static class Leggings extends SytyrItem {
		public Leggings(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.LEGGINGS));
		}

		@Override
		public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
			super.inventoryTick(itemstack, world, entity, equipmentSlot);
			if (entity instanceof Player player && (equipmentSlot != null && equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR)) {
				SytyrLeggingsTickEventProcedure.execute(entity);
			}
		}
	}

	public static class Boots extends SytyrItem {
		public Boots(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.BOOTS));
		}

		@Override
		public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
			super.inventoryTick(itemstack, world, entity, equipmentSlot);
			if (entity instanceof Player player && (equipmentSlot != null && equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR)) {
				SytyrBootsTickEventProcedure.execute(entity);
			}
		}
	}
}