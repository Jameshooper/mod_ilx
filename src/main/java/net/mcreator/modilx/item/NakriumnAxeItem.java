
package net.mcreator.modilx.item;

import net.minecraftforge.registries.ObjectHolder;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.IItemTier;
import net.minecraft.item.AxeItem;

import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class NakriumnAxeItem extends ModIlxModElements.ModElement {
	@ObjectHolder("mod_ilx:nakriumn_axe")
	public static final Item block = null;

	public NakriumnAxeItem(ModIlxModElements instance) {
		super(instance, 386);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new AxeItem(new IItemTier() {
			public int getMaxUses() {
				return 5002;
			}

			public float getEfficiency() {
				return 1003f;
			}

			public float getAttackDamage() {
				return 75.8f;
			}

			public int getHarvestLevel() {
				return 39;
			}

			public int getEnchantability() {
				return 123;
			}

			public Ingredient getRepairMaterial() {
				return Ingredient.fromStacks(new ItemStack(NakriumItem.block));
			}
		}, 1, -2.5999999999999999f, new Item.Properties().group(ItemGroup.TOOLS)) {
		}.setRegistryName("nakriumn_axe"));
	}
}
