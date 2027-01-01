
package net.mcreator.modilx.item;

import net.minecraftforge.registries.ObjectHolder;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.IItemTier;

import net.mcreator.modilx.itemgroup.IlxtuulsItemGroup;
import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class NopeehakkuItem extends ModIlxModElements.ModElement {
	@ObjectHolder("mod_ilx:nopeehakku")
	public static final Item block = null;

	public NopeehakkuItem(ModIlxModElements instance) {
		super(instance, 120);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new PickaxeItem(new IItemTier() {
			public int getMaxUses() {
				return 35;
			}

			public float getEfficiency() {
				return 85.5f;
			}

			public float getAttackDamage() {
				return 2f;
			}

			public int getHarvestLevel() {
				return 9;
			}

			public int getEnchantability() {
				return 2;
			}

			public Ingredient getRepairMaterial() {
				return Ingredient.EMPTY;
			}
		}, 1, 3.5f, new Item.Properties().group(IlxtuulsItemGroup.tab)) {
		}.setRegistryName("nopeehakku"));
	}
}
