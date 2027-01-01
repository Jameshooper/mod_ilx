package net.mcreator.modilx.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class NakriumnAxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 5002, 1003f, 0, 123, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:nakriumn_axe_repair_items")));

	public NakriumnAxeItem(Item.Properties properties) {
		super(properties.axe(TOOL_MATERIAL, 76.8f, -2.6f));
	}
}