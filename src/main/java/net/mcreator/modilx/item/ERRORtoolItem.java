package net.mcreator.modilx.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.procedures.ERRORtoolLivingEntityIsHitWithToolProcedure;

public class ERRORtoolItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 20, 4f, 0, 2, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:erro_rtool_repair_items")));

	public ERRORtoolItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, -1f, -1.2f));
	}

	@Override
	public void hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		super.hurtEnemy(itemstack, entity, sourceentity);
		ERRORtoolLivingEntityIsHitWithToolProcedure.execute(entity.level(), entity.getX(), entity.getZ(), entity, sourceentity);
	}
}