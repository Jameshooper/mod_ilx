package net.mcreator.modilx.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.modilx.init.ModIlxModFluids;

public class LooloiItem extends BucketItem {
	public LooloiItem(Item.Properties properties) {
		super(ModIlxModFluids.LOOLOI.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}