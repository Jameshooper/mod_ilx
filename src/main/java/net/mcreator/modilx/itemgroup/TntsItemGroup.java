
package net.mcreator.modilx.itemgroup;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;

import net.mcreator.modilx.block.MegatntBlock;
import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class TntsItemGroup extends ModIlxModElements.ModElement {
	public TntsItemGroup(ModIlxModElements instance) {
		super(instance, 601);
	}

	@Override
	public void initElements() {
		tab = new ItemGroup("tabtnts") {
			@OnlyIn(Dist.CLIENT)
			@Override
			public ItemStack createIcon() {
				return new ItemStack(MegatntBlock.block);
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
	}

	public static ItemGroup tab;
}
