
package net.mcreator.modilx.itemgroup;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;

import net.mcreator.modilx.item.ItymItem;
import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class IlxItemGroup extends ModIlxModElements.ModElement {
	public IlxItemGroup(ModIlxModElements instance) {
		super(instance, 448);
	}

	@Override
	public void initElements() {
		tab = new ItemGroup("tabilx") {
			@OnlyIn(Dist.CLIENT)
			@Override
			public ItemStack createIcon() {
				return new ItemStack(ItymItem.block);
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
	}

	public static ItemGroup tab;
}
