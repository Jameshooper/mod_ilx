
package net.mcreator.modilx.itemgroup;

import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.block.Blocks;

import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class HmmmmmmmItemGroup extends ModIlxModElements.ModElement {
	public HmmmmmmmItemGroup(ModIlxModElements instance) {
		super(instance, 937);
	}

	@Override
	public void initElements() {
		tab = new ItemGroup("tabhmmmmmmm") {
			@OnlyIn(Dist.CLIENT)
			@Override
			public ItemStack createIcon() {
				return new ItemStack(Blocks.REDSTONE_WIRE);
			}

			@OnlyIn(Dist.CLIENT)
			public boolean hasSearchBar() {
				return false;
			}
		};
	}

	public static ItemGroup tab;
}
