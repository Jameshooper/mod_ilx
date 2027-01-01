
package net.mcreator.modilx.item;

import net.minecraftforge.registries.ObjectHolder;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.SwordItem;
import net.minecraft.item.Item;
import net.minecraft.item.IItemTier;

import net.mcreator.modilx.itemgroup.IlxtuulsItemGroup;
import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class UpordownItem extends ModIlxModElements.ModElement {
	@ObjectHolder("mod_ilx:upordown")
	public static final Item block = null;

	public UpordownItem(ModIlxModElements instance) {
		super(instance, 1278);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new SwordItem(new IItemTier() {
			public int getMaxUses() {
				return 0;
			}

			public float getEfficiency() {
				return 4f;
			}

			public float getAttackDamage() {
				return 2.8f;
			}

			public int getHarvestLevel() {
				return 1;
			}

			public int getEnchantability() {
				return 2;
			}

			public Ingredient getRepairMaterial() {
				return Ingredient.EMPTY;
			}
		}, 3, -2f, new Item.Properties().group(IlxtuulsItemGroup.tab)) {
		}.setRegistryName("upordown"));
	}
}
