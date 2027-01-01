package net.mcreator.modilx.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class NakriumnHoeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 5002, 22f, 0, 119, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:nakriumn_hoe_repair_items")));

	public NakriumnHoeItem(Item.Properties properties) {
		super(properties.hoe(TOOL_MATERIAL, 16f, -3f));
	}
}