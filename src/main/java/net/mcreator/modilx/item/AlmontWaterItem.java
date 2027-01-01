package net.mcreator.modilx.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.modilx.init.ModIlxModFluids;

public class AlmontWaterItem extends BucketItem {
	public AlmontWaterItem(Item.Properties properties) {
		super(ModIlxModFluids.ALMONT_WATER.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}