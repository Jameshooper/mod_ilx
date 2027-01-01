
package net.mcreator.modilx.item;

import net.minecraftforge.registries.ObjectHolder;

import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.IItemTier;

import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class NakriumnPickaxeItem extends ModIlxModElements.ModElement {
	@ObjectHolder("mod_ilx:nakriumn_pickaxe")
	public static final Item block = null;

	public NakriumnPickaxeItem(ModIlxModElements instance) {
		super(instance, 385);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new PickaxeItem(new IItemTier() {
			public int getMaxUses() {
				return 10002;
			}

			public float getEfficiency() {
				return 20f;
			}

			public float getAttackDamage() {
				return 15.1f;
			}

			public int getHarvestLevel() {
				return 65;
			}

			public int getEnchantability() {
				return 119;
			}

			public Ingredient getRepairMaterial() {
				return Ingredient.fromStacks(new ItemStack(NakriumItem.block));
			}
		}, 1, -2.2999999999999998f, new Item.Properties().group(ItemGroup.TOOLS)) {
		}.setRegistryName("nakriumn_pickaxe"));
	}
}
