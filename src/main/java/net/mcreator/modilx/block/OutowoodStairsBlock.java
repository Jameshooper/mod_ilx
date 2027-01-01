
package net.mcreator.modilx.block;

import net.minecraftforge.registries.ObjectHolder;

import net.minecraft.world.IBlockReader;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.Direction;
import net.minecraft.loot.LootContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.item.BlockItem;
import net.minecraft.block.material.Material;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.BlockState;
import net.minecraft.block.Block;

import net.mcreator.modilx.itemgroup.IlxItemGroup;
import net.mcreator.modilx.ModIlxModElements;

import java.util.List;
import java.util.Collections;

@ModIlxModElements.ModElement.Tag
public class OutowoodStairsBlock extends ModIlxModElements.ModElement {
	@ObjectHolder("mod_ilx:outowood_stairs")
	public static final Block block = null;

	public OutowoodStairsBlock(ModIlxModElements instance) {
		super(instance, 328);
	}

	@Override
	public void initElements() {
		elements.blocks.add(() -> new CustomBlock());
		elements.items.add(() -> new BlockItem(block, new Item.Properties().group(IlxItemGroup.tab)).setRegistryName(block.getRegistryName()));
	}

	public static class CustomBlock extends StairsBlock {
		public CustomBlock() {
			super(() -> new Block(Block.Properties.create(Material.WOOD).sound(SoundType.WOOD)
					.hardnessAndResistance(12.900000000000002f, 8.600000000000001f).setLightLevel(s -> 0)).getDefaultState(),
					Block.Properties.create(Material.WOOD).sound(SoundType.WOOD).hardnessAndResistance(12.900000000000002f, 8.600000000000001f)
							.setLightLevel(s -> 0));
			setRegistryName("outowood_stairs");
		}

		@Override
		public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
			return 22;
		}

		@Override
		public List<ItemStack> getDrops(BlockState state, LootContext.Builder builder) {
			List<ItemStack> dropsOriginal = super.getDrops(state, builder);
			if (!dropsOriginal.isEmpty())
				return dropsOriginal;
			return Collections.singletonList(new ItemStack(this, 1));
		}
	}
}
