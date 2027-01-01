
package net.mcreator.modilx.item;

import net.minecraftforge.registries.ObjectHolder;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.IItemTier;

import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class NakriumnSwordItem extends ModIlxModElements.ModElement {
	@ObjectHolder("mod_ilx:nakriumn_sword")
	public static final Item block = null;

	public NakriumnSwordItem(ModIlxModElements instance) {
		super(instance, 103);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new SwordItem(new IItemTier() {
			public int getMaxUses() {
				return 5002;
			}

			public float getEfficiency() {
				return 22f;
			}

			public float getAttackDamage() {
				return 28.1f;
			}

			public int getHarvestLevel() {
				return 17;
			}

			public int getEnchantability() {
				return 119;
			}

			public Ingredient getRepairMaterial() {
				return Ingredient.fromStacks(new ItemStack(NakriumItem.block));
			}
		}, 3, -3f, new Item.Properties().group(ItemGroup.COMBAT)) {
		}.setRegistryName("nakriumn_sword"));
	}
}
