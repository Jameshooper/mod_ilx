package net.mcreator.modilx.block;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.network.chat.Component;

import net.mcreator.modilx.init.ModIlxModBlocks;

import java.util.function.Consumer;

public class WallpaperunbrakableBlock extends Block {
	public WallpaperunbrakableBlock(BlockBehaviour.Properties properties) {
		super(properties.sound(SoundType.WOOD).strength(-1, 3600000).ignitedByLava().instrument(NoteBlockInstrument.BASS));
	}

	public static class Item extends BlockItem {
		public Item(Item.Properties properties) {
			super(ModIlxModBlocks.WALLPAPERUNBRAKABLE.get(), properties);
		}

		@Override
		public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> componentConsumer, TooltipFlag flag) {
			super.appendHoverText(itemstack, context, tooltipDisplay, componentConsumer, flag);
			componentConsumer.accept(Component.translatable("block.mod_ilx.wallpaperunbrakable.description_0"));
		}
	}
}