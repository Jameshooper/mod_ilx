package net.mcreator.modilx.item;

import net.minecraft.world.level.Level;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.procedures.TimestoopProcedure;
import net.mcreator.modilx.procedures.GodsswordToolInHandTickProcedure;
import net.mcreator.modilx.procedures.GodsswordLivingEntityIsHitWithToolProcedure;

import javax.annotation.Nullable;

public class GodsswordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 300, 4f, 0, 2, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:godssword_repair_items")));

	public GodsswordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 8f, -1.1f).fireResistant());
	}

	@Override
	public void hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		super.hurtEnemy(itemstack, entity, sourceentity);
		GodsswordLivingEntityIsHitWithToolProcedure.execute(entity.level(), entity, sourceentity);
	}

	@Override
	public InteractionResult use(Level world, Player entity, InteractionHand hand) {
		InteractionResult ar = super.use(world, entity, hand);
		TimestoopProcedure.execute();
		return ar;
	}

	@Override
	public void inventoryTick(ItemStack itemstack, ServerLevel world, Entity entity, @Nullable EquipmentSlot equipmentSlot) {
		super.inventoryTick(itemstack, world, entity, equipmentSlot);
		if (equipmentSlot == EquipmentSlot.MAINHAND)
			GodsswordToolInHandTickProcedure.execute(world, itemstack);
	}

	@Override
	public boolean isFoil(ItemStack itemstack) {
		return true;
	}
}