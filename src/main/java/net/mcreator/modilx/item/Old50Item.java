
package net.mcreator.modilx.item;

import net.minecraftforge.registries.ObjectHolder;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Rarity;
import net.minecraft.item.MusicDiscItem;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.Item;

import net.mcreator.modilx.ModIlxModElements;

@ModIlxModElements.ModElement.Tag
public class Old50Item extends ModIlxModElements.ModElement {
	@ObjectHolder("mod_ilx:old_50")
	public static final Item block = null;

	public Old50Item(ModIlxModElements instance) {
		super(instance, 1575);
	}

	@Override
	public void initElements() {
		elements.items.add(() -> new MusicDiscItemCustom());
	}

	public static class MusicDiscItemCustom extends MusicDiscItem {
		public MusicDiscItemCustom() {
			super(0, ModIlxModElements.sounds.get(new ResourceLocation("mod_ilx:kill_streak_50")),
					new Item.Properties().group(ItemGroup.MISC).maxStackSize(1).rarity(Rarity.RARE));
			setRegistryName("old_50");
		}
	}
}
