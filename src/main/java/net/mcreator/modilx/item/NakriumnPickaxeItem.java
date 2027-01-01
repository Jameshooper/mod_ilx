package net.mcreator.modilx.item;

import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.Registries;

public class NakriumnPickaxeItem extends Item {
	private static final ToolMaterial TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 10002, 20f, 0, 119, TagKey.create(Registries.ITEM, Identifier.parse("mod_ilx:nakriumn_pickaxe_repair_items")));

	public NakriumnPickaxeItem(Item.Properties properties) {
		super(properties.pickaxe(TOOL_MATERIAL, 16.1f, -2.3f));
	}
}