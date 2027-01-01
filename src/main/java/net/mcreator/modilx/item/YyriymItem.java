package net.mcreator.modilx.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.modilx.init.ModIlxModFluids;

public class YyriymItem extends BucketItem {
	public YyriymItem(Item.Properties properties) {
		super(ModIlxModFluids.YYRIYM.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}