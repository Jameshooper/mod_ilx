package net.mcreator.modilx.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class ItymswordItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 200, 4f, 0, 2, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:itymsword_repair_items")));

	public ItymswordItem(Item.Properties properties) {
		super(properties.sword(TOOL_MATERIAL, 5f, -3f));
	}
}