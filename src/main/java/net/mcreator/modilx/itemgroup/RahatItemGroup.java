
package net.mcreator.modilx.itemgroup;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;

import net.mcreator.modilx.item.Raha10000Item;
import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class RahatItemGroup extends ModIlxModElements.ModElement {
	public RahatItemGroup(ModIlxModElements instance) {
		super(instance, 639);
	}

	@Override
	public void initElements() {
		tab = new ItemGroup("tabrahat") {
			@OnlyIn(Dist.CLIENT)
			@Override
			public ItemStack createIcon() {
				return new ItemStack(Raha10000Item.block);
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
	}

	public static ItemGroup tab;
}
