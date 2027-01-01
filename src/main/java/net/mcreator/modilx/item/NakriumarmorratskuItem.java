package net.mcreator.modilx.item;

import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.tags.TagKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;

import net.mcreator.modilx.procedures.Taaaa2Procedure;

import javax.annotation.Nullable;

import java.util.Map;

public abstract class NakriumarmorratskuItem extends Item {
	public static ArmorMaterial ARMOR_MATERIAL = new ArmorMaterial(98, Map.of(ArmorType.BOOTS, 900, ArmorType.LEGGINGS, 1024, ArmorType.CHESTPLATE, 22, ArmorType.HELMET, 900, ArmorType.BODY, 22), 59,
			BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.EMPTY), 0f, 0f, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:nakriumarmorratsku_repair_items")),
			ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.parse("mod_ilx:nakriumarmorratsku")));

	private NakriumarmorratskuItem(Item.Properties properties) {
		super(properties);
	}

	public static class Chestplate extends NakriumarmorratskuItem {
		public Chestplate(Item.Properties properties) {
			super(properties.humanoidArmor(ARMOR_MATERIAL, ArmorType.CHESTPLATE));
		}

		@Override
		public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
			super.inventoryTick(itemstack, world, entity, equipmentSlot);
			if (entity instanceof Player player && (equipmentSlot != null && equipmentSlot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR)) {
				Taaaa2Procedure.execute(entity);
			}
		}
	}
}