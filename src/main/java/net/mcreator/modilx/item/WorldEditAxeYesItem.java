package net.mcreator.modilx.item;

import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

import net.mcreator.modilx.procedures.WorldEditAxeYesRightClickedOnBlockSetProcedure;
import net.mcreator.modilx.procedures.WorldEditAxeYesRightClickedOnBlockProcedure;

public class WorldEditAxeYesItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 100, 10f, 0, 6, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:world_edit_axe_yes_repair_items")));

	public WorldEditAxeYesItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 6f, -3.5f));
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		super.useOn(context);
		WorldEditAxeYesRightClickedOnBlockProcedure.execute(context.getClickedPos().getX(), context.getClickedPos().getY(), context.getClickedPos().getZ(), context.getPlayer(), context.getItemInHand());
		return InteractionResult.SUCCESS;
	}

	@Override
	public boolean onEntitySwing(ItemStack itemstack, LivingEntity entity, InteractionHand hand) {
		boolean retval = super.onEntitySwing(itemstack, entity, hand);
		WorldEditAxeYesRightClickedOnBlockSetProcedure.execute(entity, itemstack);
		return retval;
	}
}