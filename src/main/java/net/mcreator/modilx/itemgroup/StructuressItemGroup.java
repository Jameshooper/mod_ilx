
package net.mcreator.modilx.itemgroup;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;

import net.mcreator.modilx.item.PlacerItem;
import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class StructuressItemGroup extends ModIlxModElements.ModElement {
	public StructuressItemGroup(ModIlxModElements instance) {
		super(instance, 1513);
	}

	@Override
	public void initElements() {
		tab = new ItemGroup("tabstructuress") {
			@OnlyIn(Dist.CLIENT)
			@Override
			public ItemStack createIcon() {
				return new ItemStack(PlacerItem.block);
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return true;
			}
		}.setBackgroundImageName("item_search.png");
	}

	public static ItemGroup tab;
}
