package net.mcreator.modilx.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.procedures.MikkikylmykkiliinimieksuLivingEntityIsHitWithToolProcedure;

public class MikkikylmykkiliinimieksuItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 500, 9f, 0, 13, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:mikkikylmykkiliinimieksu_repair_items")));

	public MikkikylmykkiliinimieksuItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 15.5f, -0.5f));
	}

	@Override
	public void hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
		super.hurtEnemy(itemstack, entity, sourceentity);
		MikkikylmykkiliinimieksuLivingEntityIsHitWithToolProcedure.execute(entity.level(), entity.getX(), entity.getY(), entity.getZ());
	}
}