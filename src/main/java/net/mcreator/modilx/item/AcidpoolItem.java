package net.mcreator.modilx.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BucketItem;

import net.mcreator.modilx.init.ModIlxModFluids;

public class AcidpoolItem extends BucketItem {
	public AcidpoolItem(Item.Properties properties) {
		super(ModIlxModFluids.ACIDPOOL.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1)

		);
	}
}