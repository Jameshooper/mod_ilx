package net.mcreator.modilx.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class NopeehakkuItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 35, 85.5f, 0, 2, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:nopeehakku_repair_items")));

	public NopeehakkuItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 3f, 3.5f));
	}
}